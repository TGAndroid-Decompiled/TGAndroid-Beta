package defpackage;

import android.os.SystemClock;
public final class ae4 implements gs4 {
    @Override
    public final void a() {
        ee4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ee4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ee4.c = elapsedRealtime;
        }
        ee4.b = 0L;
    }
}
