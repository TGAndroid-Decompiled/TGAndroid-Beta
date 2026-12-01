package defpackage;

import android.os.SystemClock;
public final class sp5 {
    public final int a;
    public final iq5 b;

    public sp5(iq5 iq5Var, int i) {
        this.b = iq5Var;
        this.a = i;
    }

    public final void a(lf4 lf4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = lf4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        lf4Var.S = elapsedRealtime;
        final int i = this.a;
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                nr7.f(i).k(nr7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
