package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class fn8 implements Comparator {
    public final mn8 a;

    public fn8(mn8 mn8Var) {
        this.a = mn8Var;
    }

    public final int a(ln8 ln8Var) {
        TLRPC.Poll poll = this.a.o1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, ln8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((ln8) obj);
        int a2 = a((ln8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
