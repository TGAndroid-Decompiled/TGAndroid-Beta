package defpackage;

import android.os.SystemClock;
public abstract class u3e {
    public static final g3e a;

    static {
        g3e g3eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            g3eVar = new g3e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            g3eVar = new g3e((byte) 1);
        }
        a = g3eVar;
    }
}
