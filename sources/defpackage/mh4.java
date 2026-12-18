package defpackage;

import android.os.SystemClock;
public final class mh4 implements cw4 {
    @Override
    public final void a() {
        qh4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = qh4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            qh4.c = elapsedRealtime;
        }
        qh4.b = 0L;
    }
}
