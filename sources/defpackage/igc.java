package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class igc implements Executor {
    public static final igc a;
    public static final Handler b;
    public static final igc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new igc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static igc valueOf(String str) {
        return (igc) Enum.valueOf(igc.class, str);
    }

    public static igc[] values() {
        return (igc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
