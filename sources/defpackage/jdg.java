package defpackage;

import android.os.SystemClock;
public abstract class jdg {
    public static final vcg a;

    static {
        vcg vcgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            vcgVar = new vcg((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            vcgVar = new vcg((byte) 1);
        }
        a = vcgVar;
    }
}
