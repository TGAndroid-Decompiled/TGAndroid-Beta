package defpackage;

import android.os.SystemClock;
public final class mo5 {
    public final int a;
    public final dp5 b;

    public mo5(dp5 dp5Var, int i) {
        this.b = dp5Var;
        this.a = i;
    }

    public final void a(qe4 qe4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = qe4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        qe4Var.S = elapsedRealtime;
        final int i = this.a;
        hm.c3(new Runnable() {
            @Override
            public final void run() {
                op7.f(i).k(op7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
