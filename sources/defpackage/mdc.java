package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class mdc implements Executor {
    public static final mdc a;
    public static final Handler b;
    public static final mdc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new mdc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static mdc valueOf(String str) {
        return (mdc) Enum.valueOf(mdc.class, str);
    }

    public static mdc[] values() {
        return (mdc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
