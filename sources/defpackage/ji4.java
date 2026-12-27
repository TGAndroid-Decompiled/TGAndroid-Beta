package defpackage;

import android.os.SystemClock;
public final class ji4 implements ax4 {
    @Override
    public final void a() {
        ni4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ni4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ni4.c = elapsedRealtime;
        }
        ni4.b = 0L;
    }
}
