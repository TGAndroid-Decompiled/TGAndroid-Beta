package defpackage;

import android.os.SystemClock;
public final class et5 {
    public final int a;
    public final ut5 b;

    public et5(ut5 ut5Var, int i) {
        this.b = ut5Var;
        this.a = i;
    }

    public final void a(oh4 oh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = oh4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        oh4Var.S = elapsedRealtime;
        final int i = this.a;
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                uv7.f(i).k(uv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
