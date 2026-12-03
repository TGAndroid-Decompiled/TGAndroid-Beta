package defpackage;

import android.os.SystemClock;
public final class sc4 implements cr4 {
    @Override
    public final void a() {
        wc4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = wc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            wc4.c = elapsedRealtime;
        }
        wc4.b = 0L;
    }
}
