package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class en8 implements Comparator {
    public final ln8 a;

    public en8(ln8 ln8Var) {
        this.a = ln8Var;
    }

    public final int a(kn8 kn8Var) {
        TLRPC.Poll poll = this.a.o1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, kn8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((kn8) obj);
        int a2 = a((kn8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
