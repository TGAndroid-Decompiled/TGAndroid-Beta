package defpackage;

import android.os.SystemClock;
public final class jd4 implements qr4 {
    @Override
    public final void a() {
        nd4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = nd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            nd4.c = elapsedRealtime;
        }
        nd4.b = 0L;
    }
}
