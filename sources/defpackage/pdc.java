package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class pdc implements Executor {
    public static final pdc a;
    public static final Handler b;
    public static final pdc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new pdc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static pdc valueOf(String str) {
        return (pdc) Enum.valueOf(pdc.class, str);
    }

    public static pdc[] values() {
        return (pdc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
