package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class pq8 implements Comparator {
    public final wq8 a;

    public pq8(wq8 wq8Var) {
        this.a = wq8Var;
    }

    public final int a(vq8 vq8Var) {
        TLRPC.Poll poll = this.a.o1;
        int size = poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(poll.answers.get(i).option, vq8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((vq8) obj);
        int a2 = a((vq8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
