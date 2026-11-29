package defpackage;

import android.os.SystemClock;
public abstract class cjd {
    public static final oid a;

    static {
        oid oidVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            oidVar = new oid((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            oidVar = new oid((byte) 1);
        }
        a = oidVar;
    }
}
