package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class re2 implements Runnable {
    public final te2 a;

    public re2(te2 te2Var) {
        this.a = te2Var;
    }

    @Override
    public final void run() {
        int i;
        te2 te2Var = this.a;
        vn6 vn6Var = te2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < vn6Var.m()) {
            long j = vn6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) vn6Var.f(j)).lastSpeakTime >= 500) {
                vn6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = te2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = li7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = zr8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = li7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = zr8.o(j, "remove from speaking ", " ");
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
        if (vn6Var.m() > 0) {
            am.g3(te2Var.Q, 550L);
        }
        if (z) {
            ru7.f(te2Var.C.a).k(ru7.z2, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
        }
    }
}
