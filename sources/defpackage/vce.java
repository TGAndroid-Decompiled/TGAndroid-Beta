package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class vce implements Executor {
    public static final vce a;
    public static final Handler b;
    public static final vce[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new vce[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static vce valueOf(String str) {
        return (vce) Enum.valueOf(vce.class, str);
    }

    public static vce[] values() {
        return (vce[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
