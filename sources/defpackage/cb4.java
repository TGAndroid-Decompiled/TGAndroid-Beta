package defpackage;

import android.os.SystemClock;
public final class cb4 implements lp4 {
    @Override
    public final void a() {
        gb4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = gb4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            gb4.c = elapsedRealtime;
        }
        gb4.b = 0L;
    }
}
