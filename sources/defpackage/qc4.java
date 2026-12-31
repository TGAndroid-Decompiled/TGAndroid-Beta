package defpackage;

import android.os.SystemClock;
public final class qc4 implements oq4 {
    @Override
    public final void a() {
        sc4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = sc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            sc4.c = elapsedRealtime;
        }
        sc4.b = 0L;
    }
}
