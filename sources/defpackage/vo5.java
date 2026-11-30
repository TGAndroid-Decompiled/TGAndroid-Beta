package defpackage;

import android.os.SystemClock;
public final class vo5 {
    public final int a;
    public final lp5 b;

    public vo5(lp5 lp5Var, int i) {
        this.b = lp5Var;
        this.a = i;
    }

    public final void a(pe4 pe4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = pe4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        pe4Var.S = elapsedRealtime;
        final int i = this.a;
        hl.d3(new Runnable() {
            @Override
            public final void run() {
                lq7.f(i).k(lq7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
