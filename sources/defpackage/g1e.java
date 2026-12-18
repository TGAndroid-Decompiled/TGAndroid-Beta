package defpackage;

import android.os.SystemClock;
public abstract class g1e {
    public static final s0e a;

    static {
        s0e s0eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            s0eVar = new s0e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            s0eVar = new s0e((byte) 1);
        }
        a = s0eVar;
    }
}
