package defpackage;

import android.os.SystemClock;
public abstract class ikd {
    public static final ujd a;

    static {
        ujd ujdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ujdVar = new ujd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ujdVar = new ujd((byte) 1);
        }
        a = ujdVar;
    }
}
