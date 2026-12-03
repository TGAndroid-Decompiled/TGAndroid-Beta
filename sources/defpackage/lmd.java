package defpackage;

import android.os.SystemClock;
public abstract class lmd {
    public static final xld a;

    static {
        xld xldVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            xldVar = new xld((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            xldVar = new xld((byte) 1);
        }
        a = xldVar;
    }
}
