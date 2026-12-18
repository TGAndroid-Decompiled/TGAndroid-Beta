package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class cy8 implements Comparator {
    public final jy8 a;

    public cy8(jy8 jy8Var) {
        this.a = jy8Var;
    }

    public final int a(iy8 iy8Var) {
        TLRPC.Poll poll = this.a.r1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, iy8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((iy8) obj);
        int a2 = a((iy8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
