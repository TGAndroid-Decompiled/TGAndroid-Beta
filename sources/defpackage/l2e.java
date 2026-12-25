package defpackage;

import android.os.SystemClock;
public abstract class l2e {
    public static final x1e a;

    static {
        x1e x1eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            x1eVar = new x1e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            x1eVar = new x1e((byte) 1);
        }
        a = x1eVar;
    }
}
