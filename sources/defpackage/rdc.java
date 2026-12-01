package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class rdc implements Executor {
    public static final rdc a;
    public static final Handler b;
    public static final rdc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new rdc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static rdc valueOf(String str) {
        return (rdc) Enum.valueOf(rdc.class, str);
    }

    public static rdc[] values() {
        return (rdc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
