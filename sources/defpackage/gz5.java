package defpackage;

import android.os.SystemClock;
public final class gz5 {
    public final int a;
    public final wz5 b;

    public gz5(wz5 wz5Var, int i) {
        this.b = wz5Var;
        this.a = i;
    }

    public final void a(hm4 hm4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = hm4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        hm4Var.S = elapsedRealtime;
        final int i = this.a;
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                j38.f(i).k(j38.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
