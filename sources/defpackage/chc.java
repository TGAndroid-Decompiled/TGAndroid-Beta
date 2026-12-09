package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class chc implements Executor {
    public static final chc a;
    public static final Handler b;
    public static final chc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new chc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static chc valueOf(String str) {
        return (chc) Enum.valueOf(chc.class, str);
    }

    public static chc[] values() {
        return (chc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
