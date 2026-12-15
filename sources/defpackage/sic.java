package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class sic implements Executor {
    public static final sic a;
    public static final Handler b;
    public static final sic[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new sic[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static sic valueOf(String str) {
        return (sic) Enum.valueOf(sic.class, str);
    }

    public static sic[] values() {
        return (sic[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
