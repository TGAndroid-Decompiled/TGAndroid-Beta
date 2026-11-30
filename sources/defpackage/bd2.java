package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;
public final class bd2 implements Runnable {
    public final dd2 a;

    public bd2(dd2 dd2Var) {
        this.a = dd2Var;
    }

    @Override
    public final void run() {
        int i;
        dd2 dd2Var = this.a;
        ej6 ej6Var = dd2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < ej6Var.m()) {
            long j = ej6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) ej6Var.f(j)).lastSpeakTime >= 500) {
                ej6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = dd2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = ce7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = km8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    ks2.x(o, str, "GroupCall");
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = ce7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = km8.o(j, "remove from speaking ", " ");
                    if (M0 != null) {
                        str = M0.title;
                    }
                    ks2.x(o2, str, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (ej6Var.m() > 0) {
            gl.e3(dd2Var.Q, 550L);
        }
        if (z) {
            ep7.f(dd2Var.C.a).k(ep7.y2, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
        }
    }
}
