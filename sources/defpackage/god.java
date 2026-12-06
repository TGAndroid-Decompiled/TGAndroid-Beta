package defpackage;

import android.os.SystemClock;
public abstract class god {
    public static final snd a;

    static {
        snd sndVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            sndVar = new snd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            sndVar = new snd((byte) 1);
        }
        a = sndVar;
    }
}
