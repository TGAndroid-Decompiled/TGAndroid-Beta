package defpackage;

import android.os.SystemClock;
public final class br5 {
    public final int a;
    public final rr5 b;

    public br5(rr5 rr5Var, int i) {
        this.b = rr5Var;
        this.a = i;
    }

    public final void a(ug4 ug4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = ug4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        ug4Var.S = elapsedRealtime;
        final int i = this.a;
        ul.e3(new Runnable() {
            @Override
            public final void run() {
                yt7.f(i).k(yt7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
