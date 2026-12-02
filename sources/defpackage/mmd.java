package defpackage;

import android.os.SystemClock;
public abstract class mmd {
    public static final yld a;

    static {
        yld yldVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            yldVar = new yld((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            yldVar = new yld((byte) 1);
        }
        a = yldVar;
    }
}
