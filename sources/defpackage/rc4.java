package defpackage;

import android.os.SystemClock;
public final class rc4 implements ar4 {
    @Override
    public final void a() {
        vc4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = vc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            vc4.c = elapsedRealtime;
        }
        vc4.b = 0L;
    }
}
