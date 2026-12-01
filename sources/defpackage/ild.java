package defpackage;

import android.os.SystemClock;
public abstract class ild {
    public static final ukd a;

    static {
        ukd ukdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ukdVar = new ukd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ukdVar = new ukd((byte) 1);
        }
        a = ukdVar;
    }
}
