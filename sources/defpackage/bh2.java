package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class bh2 implements Runnable {
    public final dh2 a;

    public bh2(dh2 dh2Var) {
        this.a = dh2Var;
    }

    @Override
    public final void run() {
        int i;
        dh2 dh2Var = this.a;
        jv6 jv6Var = dh2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < jv6Var.m()) {
            long j = jv6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) jv6Var.f(j)).lastSpeakTime >= 500) {
                jv6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = dh2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User b2 = cq7.w1(k5Var.a).b2(Long.valueOf(j));
                    StringBuilder o = k09.o(j, "remove from speaking ", " ");
                    if (b2 != null) {
                        str = b2.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(-j));
                    StringBuilder o2 = k09.o(j, "remove from speaking ", " ");
                    if (O0 != null) {
                        str = O0.title;
                    }
                    o2.append(str);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (jv6Var.m() > 0) {
            cn.h3(dh2Var.Q, 550L);
        }
        if (z) {
            v28.f(dh2Var.C.a).k(v28.z2, Long.valueOf(dh2Var.c), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
        }
    }
}
