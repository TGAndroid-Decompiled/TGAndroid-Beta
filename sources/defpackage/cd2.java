package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;
public final class cd2 implements Runnable {
    public final ed2 a;

    public cd2(ed2 ed2Var) {
        this.a = ed2Var;
    }

    @Override
    public final void run() {
        int i;
        ed2 ed2Var = this.a;
        ik6 ik6Var = ed2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < ik6Var.m()) {
            long j = ik6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) ik6Var.f(j)).lastSpeakTime >= 500) {
                ik6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = ed2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = ef7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = tn8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    ls2.w(o, str, "GroupCall");
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = ef7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = tn8.o(j, "remove from speaking ", " ");
                    if (M0 != null) {
                        str = M0.title;
                    }
                    ls2.w(o2, str, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (ik6Var.m() > 0) {
            hl.e3(ed2Var.Q, 550L);
        }
        if (z) {
            lq7.f(ed2Var.C.a).k(lq7.x2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
        }
    }
}
