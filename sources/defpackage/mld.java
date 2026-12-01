package defpackage;

import android.os.SystemClock;
public abstract class mld {
    public static final ykd a;

    static {
        ykd ykdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ykdVar = new ykd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ykdVar = new ykd((byte) 1);
        }
        a = ykdVar;
    }
}
