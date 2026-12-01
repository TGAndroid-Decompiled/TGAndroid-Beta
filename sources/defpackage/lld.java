package defpackage;

import android.os.SystemClock;
public abstract class lld {
    public static final xkd a;

    static {
        xkd xkdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            xkdVar = new xkd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            xkdVar = new xkd((byte) 1);
        }
        a = xkdVar;
    }
}
