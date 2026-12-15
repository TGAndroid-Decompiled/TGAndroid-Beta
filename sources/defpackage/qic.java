package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class qic implements Executor {
    public static final qic a;
    public static final Handler b;
    public static final qic[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new qic[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static qic valueOf(String str) {
        return (qic) Enum.valueOf(qic.class, str);
    }

    public static qic[] values() {
        return (qic[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
