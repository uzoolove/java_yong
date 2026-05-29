package exam.java.basic;

public class TodoListSolve {
    // 1. 할 일 목록 배열을 전달받아 전체 할 일 개수를 반환하는 메서드
    int getTodoCount(String[] list) {
        return list.length;
    }

    // 2. 할 일 목록 배열을 전달받아 번호와 함께 목록을 출력하는 메서드
    void printTodoList(String[] list) {
        for (int i = 0; i < list.length; i++) {
            System.out.println((i + 1) + ". " + list[i]);
        }
    }

    void main() {
        // 3. 문자열 배열 변수 todayTodoList 선언
        String[] todayTodoList;
        // 4. 문자열 배열 생성 및 할 일 목록 초기화
        todayTodoList = new String[] {"자바 공부하기", "운동하기", "독서하기"};

        // 5. 전체 할 일 개수를 가져오는 메서드 호출
        int count = getTodoCount(todayTodoList);
        System.out.println("오늘의 할 일 개수: " + count + "개");
        System.out.println("오늘의 할 일 목록");
        System.out.println("----------------");

        // 6. 할 일 목록을 출력하는 메서드 호출
        printTodoList(todayTodoList);

        System.out.println(); // 한 줄 개행

        // 5개짜리 내일의 할 일 목록 생성 및 출력
        String[] tomorrowTodoList = {"마트가기", "청소하기", "우편물찾기", "부모님께 전화하기", "저녁식사 준비하기"};
        count = getTodoCount(tomorrowTodoList);
        System.out.println("내일의 할 일 개수: " + count + "개");
        System.out.println("내일의 할 일 목록");
        System.out.println("----------------");
        printTodoList(tomorrowTodoList);
    }
}

/*
## 정답 및 해설

[ 빈칸 1 ]
정답: int
해설: getTodoCount 메서드는 배열의 크기(정수값)를 반환하므로 메서드의 반환 타입으로 int를 작성해야 합니다.

[ 빈칸 2 ]
정답: length
해설: 3개짜리 배열과 5개짜리 배열 모두에 범용적으로 작동해야 하므로, 특정 숫자(3이나 5)가 아닌 배열의 전체 요소 개수(크기)를 구하는 속성인 length를 지정해야 합니다.

[ 빈칸 3 ]
정답: void
해설: printTodoList 메서드는 내역을 출력하기만 하고 별도로 반환하는 값이 없으므로 반환 타입으로 void를 지정해야 합니다.

[ 빈칸 4 ]
정답: length
해설: 전달받는 배열의 길이에 맞게 루프 조건식이 동적으로 처리되어야 하므로 배열 크기 속인 length를 지정해야 합니다.

[ 빈칸 5 ]
정답: i
해설: 반복문이 진행됨에 따라 순차적으로 배열의 요소에 접근하기 위해 루프 제어 변수인 i를 인덱스 번호로 대입해야 합니다.

[ 빈칸 6 ]
정답: String[]
해설: 여러 개의 문자열(String)을 저장할 수 있는 배열 변수를 선언할 때는 변수의 타입으로 String[]을 지정해야 합니다.

[ 빈칸 7 ]
정답: new String[]
해설: 선언과 대입이 별도의 행으로 분리된 배열 변수에 값을 할당할 때는 우측에 'new 데이터타입[]'을 명시적으로 붙여 배열 인스턴스를 생성해야 합니다.

[ 빈칸 8 ]
정답: getTodoCount
해설: 배열에 담긴 할 일 목록의 전체 개수를 연산하여 반환받기 위해 getTodoCount 메서드를 호출해야 합니다. (오늘과 내일 목록 모두 동일한 메서드를 사용합니다.)

[ 빈칸 9 ]
정답: count
해설: getTodoCount 메서드로부터 계산하여 받아온 할 일 개수가 담겨 있는 정수형 변수인 count를 대입하여 출력해야 합니다.

[ 빈칸 10 ]
정답: printTodoList
해설: 할 일 목록 전체를 화면에 번호와 함께 출력하기 위해 printTodoList 메서드를 호출해야 합니다. (오늘과 내일 목록 모두 동일한 메서드를 사용합니다.)
*/