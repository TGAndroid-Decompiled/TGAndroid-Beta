package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class pz8 implements Comparator {
    public final wz8 a;

    public pz8(wz8 wz8Var) {
        this.a = wz8Var;
    }

    public final int a(vz8 vz8Var) {
        TLRPC.Poll poll = this.a.r1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, vz8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((vz8) obj);
        int a2 = a((vz8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
