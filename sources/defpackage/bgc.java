package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class bgc implements Executor {
    public static final bgc a;
    public static final Handler b;
    public static final bgc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new bgc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static bgc valueOf(String str) {
        return (bgc) Enum.valueOf(bgc.class, str);
    }

    public static bgc[] values() {
        return (bgc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
