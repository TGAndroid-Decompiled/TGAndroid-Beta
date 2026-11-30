package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class dbc implements Executor {
    public static final dbc a;
    public static final Handler b;
    public static final dbc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new dbc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static dbc valueOf(String str) {
        return (dbc) Enum.valueOf(dbc.class, str);
    }

    public static dbc[] values() {
        return (dbc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
