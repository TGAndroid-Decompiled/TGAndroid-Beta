package defpackage;

import android.os.SystemClock;
public final class kd4 implements sr4 {
    @Override
    public final void a() {
        od4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = od4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            od4.c = elapsedRealtime;
        }
        od4.b = 0L;
    }
}
