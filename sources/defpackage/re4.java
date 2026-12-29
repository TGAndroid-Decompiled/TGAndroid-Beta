package defpackage;

import android.os.SystemClock;
public final class re4 implements ct4 {
    @Override
    public final void a() {
        ve4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ve4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ve4.c = elapsedRealtime;
        }
        ve4.b = 0L;
    }
}
