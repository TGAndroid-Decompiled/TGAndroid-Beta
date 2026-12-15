package defpackage;

import android.os.SystemClock;
public final class bt5 {
    public final int a;
    public final rt5 b;

    public bt5(rt5 rt5Var, int i) {
        this.b = rt5Var;
        this.a = i;
    }

    public final void a(nh4 nh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = nh4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        nh4Var.S = elapsedRealtime;
        final int i = this.a;
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                rv7.f(i).k(rv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
