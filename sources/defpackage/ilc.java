package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class ilc implements Executor {
    public static final ilc a;
    public static final Handler b;
    public static final ilc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new ilc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static ilc valueOf(String str) {
        return (ilc) Enum.valueOf(ilc.class, str);
    }

    public static ilc[] values() {
        return (ilc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
