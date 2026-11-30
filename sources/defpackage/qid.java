package defpackage;

import android.os.SystemClock;
public abstract class qid {
    public static final cid a;

    static {
        cid cidVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            cidVar = new cid((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            cidVar = new cid((byte) 1);
        }
        a = cidVar;
    }
}
