package defpackage;

import android.os.SystemClock;
public abstract class dhg {
    public static final pgg a;

    static {
        pgg pggVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            pggVar = new pgg((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            pggVar = new pgg((byte) 1);
        }
        a = pggVar;
    }
}
