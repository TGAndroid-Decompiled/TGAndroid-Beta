package defpackage;

import android.os.SystemClock;
public final class pt5 {
    public final int a;
    public final fu5 b;

    public pt5(fu5 fu5Var, int i) {
        this.b = fu5Var;
        this.a = i;
    }

    public final void a(lh4 lh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = lh4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        lh4Var.S = elapsedRealtime;
        final int i = this.a;
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                xw7.f(i).k(xw7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
