package defpackage;

import android.os.SystemClock;
public abstract class gud {
    public static final std a;

    static {
        std stdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            stdVar = new std((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            stdVar = new std((byte) 1);
        }
        a = stdVar;
    }
}
