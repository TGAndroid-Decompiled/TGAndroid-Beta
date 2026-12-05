package defpackage;

import android.os.SystemClock;
public final class uq5 {
    public final int a;
    public final kr5 b;

    public uq5(kr5 kr5Var, int i) {
        this.b = kr5Var;
        this.a = i;
    }

    public final void a(qg4 qg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = qg4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        qg4Var.S = elapsedRealtime;
        final int i = this.a;
        pl.e3(new Runnable() {
            @Override
            public final void run() {
                rt7.f(i).k(rt7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
