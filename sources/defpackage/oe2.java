package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class oe2 implements Runnable {
    public final qe2 a;

    public oe2(qe2 qe2Var) {
        this.a = qe2Var;
    }

    @Override
    public final void run() {
        int i;
        qe2 qe2Var = this.a;
        qm6 qm6Var = qe2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < qm6Var.m()) {
            long j = qm6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) qm6Var.f(j)).lastSpeakTime >= 500) {
                qm6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = qe2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = er8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = qh7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = er8.o(j, "remove from speaking ", " ");
                    if (M0 != null) {
                        str = M0.title;
                    }
                    o2.append(str);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (qm6Var.m() > 0) {
            ul.f3(qe2Var.Q, 550L);
        }
        if (z) {
            yt7.f(qe2Var.C.a).k(yt7.z2, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
        }
    }
}
