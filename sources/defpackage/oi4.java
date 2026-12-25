package defpackage;

import android.os.SystemClock;
public final class oi4 implements ex4 {
    @Override
    public final void a() {
        si4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = si4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            si4.c = elapsedRealtime;
        }
        si4.b = 0L;
    }
}
