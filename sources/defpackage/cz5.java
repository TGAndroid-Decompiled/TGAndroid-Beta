package defpackage;

import android.os.SystemClock;
public final class cz5 {
    public final int a;
    public final sz5 b;

    public cz5(sz5 sz5Var, int i) {
        this.b = sz5Var;
        this.a = i;
    }

    public final void a(fm4 fm4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = fm4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        fm4Var.S = elapsedRealtime;
        final int i = this.a;
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                v28.f(i).k(v28.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
