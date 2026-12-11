package defpackage;

import android.os.SystemClock;
public abstract class sod {
    public static final eod a;

    static {
        eod eodVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            eodVar = new eod((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            eodVar = new eod((byte) 1);
        }
        a = eodVar;
    }
}
