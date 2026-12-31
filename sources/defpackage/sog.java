package defpackage;

import android.os.SystemClock;
public abstract class sog {
    public static final eog a;

    static {
        eog eogVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            eogVar = new eog((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            eogVar = new eog((byte) 1);
        }
        a = eogVar;
    }
}
