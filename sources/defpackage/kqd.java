package defpackage;

import android.os.SystemClock;
public abstract class kqd {
    public static final wpd a;

    static {
        wpd wpdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            wpdVar = new wpd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            wpdVar = new wpd((byte) 1);
        }
        a = wpdVar;
    }
}
