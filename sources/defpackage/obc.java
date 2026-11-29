package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class obc implements Executor {
    public static final obc a;
    public static final Handler b;
    public static final obc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new obc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static obc valueOf(String str) {
        return (obc) Enum.valueOf(obc.class, str);
    }

    public static obc[] values() {
        return (obc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
