package defpackage;

import android.os.SystemClock;
public abstract class uqd {
    public static final gqd a;

    static {
        gqd gqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            gqdVar = new gqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            gqdVar = new gqd((byte) 1);
        }
        a = gqdVar;
    }
}
