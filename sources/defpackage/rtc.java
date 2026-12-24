package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class rtc implements Executor {
    public static final rtc a;
    public static final Handler b;
    public static final rtc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new rtc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static rtc valueOf(String str) {
        return (rtc) Enum.valueOf(rtc.class, str);
    }

    public static rtc[] values() {
        return (rtc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
