package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class je2 implements Runnable {
    public final le2 a;

    public je2(le2 le2Var) {
        this.a = le2Var;
    }

    @Override
    public final void run() {
        int i;
        le2 le2Var = this.a;
        zl6 zl6Var = le2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < zl6Var.m()) {
            long j = zl6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) zl6Var.f(j)).lastSpeakTime >= 500) {
                zl6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = le2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = yg7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = np8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = yg7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = np8.o(j, "remove from speaking ", " ");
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
        if (zl6Var.m() > 0) {
            ol.e3(le2Var.Q, 550L);
        }
        if (z) {
            ds7.f(le2Var.C.a).k(ds7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
        }
    }
}
