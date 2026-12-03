package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class ke2 implements Runnable {
    public final me2 a;

    public ke2(me2 me2Var) {
        this.a = me2Var;
    }

    @Override
    public final void run() {
        int i;
        me2 me2Var = this.a;
        bm6 bm6Var = me2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < bm6Var.m()) {
            long j = bm6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) bm6Var.f(j)).lastSpeakTime >= 500) {
                bm6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = me2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = op8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = ah7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = op8.o(j, "remove from speaking ", " ");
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
        if (bm6Var.m() > 0) {
            pl.f3(me2Var.Q, 550L);
        }
        if (z) {
            es7.f(me2Var.C.a).k(es7.x2, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
        }
    }
}
