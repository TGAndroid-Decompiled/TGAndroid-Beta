package defpackage;

import android.os.SystemClock;
public final class cd4 implements kr4 {
    @Override
    public final void a() {
        gd4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = gd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            gd4.c = elapsedRealtime;
        }
        gd4.b = 0L;
    }
}
