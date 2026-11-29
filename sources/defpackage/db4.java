package defpackage;

import android.os.SystemClock;
public final class db4 implements lp4 {
    @Override
    public final void a() {
        hb4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = hb4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            hb4.c = elapsedRealtime;
        }
        hb4.b = 0L;
    }
}
