package defpackage;

import android.os.SystemClock;
public final class qe4 implements bt4 {
    @Override
    public final void a() {
        ue4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ue4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ue4.c = elapsedRealtime;
        }
        ue4.b = 0L;
    }
}
