package defpackage;

import android.os.SystemClock;
public final class rn5 {
    public final int a;
    public final ho5 b;

    public rn5(ho5 ho5Var, int i) {
        this.b = ho5Var;
        this.a = i;
    }

    public final void a(je4 je4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = je4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        je4Var.S = elapsedRealtime;
        final int i = this.a;
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                ep7.f(i).k(ep7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
