package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class py8 implements Comparator {
    public final xy8 a;

    public py8(xy8 xy8Var) {
        this.a = xy8Var;
    }

    public final int a(wy8 wy8Var) {
        TLRPC.Poll poll = this.a.r1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, wy8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((wy8) obj);
        int a2 = a((wy8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
