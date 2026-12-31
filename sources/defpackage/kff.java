package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class kff implements Executor {
    public static final kff a;
    public static final Handler b;
    public static final kff[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new kff[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static kff valueOf(String str) {
        return (kff) Enum.valueOf(kff.class, str);
    }

    public static kff[] values() {
        return (kff[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
