package defpackage;

import android.os.SystemClock;
public abstract class bod {
    public static final nnd a;

    static {
        nnd nndVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            nndVar = new nnd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            nndVar = new nnd((byte) 1);
        }
        a = nndVar;
    }
}
