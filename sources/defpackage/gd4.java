package defpackage;

import android.os.SystemClock;
public final class gd4 implements mr4 {
    @Override
    public final void a() {
        kd4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = kd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            kd4.c = elapsedRealtime;
        }
        kd4.b = 0L;
    }
}
