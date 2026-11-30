package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class kcc implements Executor {
    public static final kcc a;
    public static final Handler b;
    public static final kcc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new kcc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static kcc valueOf(String str) {
        return (kcc) Enum.valueOf(kcc.class, str);
    }

    public static kcc[] values() {
        return (kcc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
