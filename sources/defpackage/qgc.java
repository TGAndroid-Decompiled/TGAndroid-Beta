package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class qgc implements Executor {
    public static final qgc a;
    public static final Handler b;
    public static final qgc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new qgc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static qgc valueOf(String str) {
        return (qgc) Enum.valueOf(qgc.class, str);
    }

    public static qgc[] values() {
        return (qgc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
