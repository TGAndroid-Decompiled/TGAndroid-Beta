package defpackage;

import android.os.SystemClock;
public abstract class bnf {
    public static final nmf a;

    static {
        nmf nmfVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            nmfVar = new nmf((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            nmfVar = new nmf((byte) 1);
        }
        a = nmfVar;
    }
}
