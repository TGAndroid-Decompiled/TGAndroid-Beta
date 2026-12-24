package defpackage;

import android.os.SystemClock;
public final class qi4 implements gx4 {
    @Override
    public final void a() {
        ui4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ui4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ui4.c = elapsedRealtime;
        }
        ui4.b = 0L;
    }
}
