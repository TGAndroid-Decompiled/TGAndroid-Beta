package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class uic implements Executor {
    public static final uic a;
    public static final Handler b;
    public static final uic[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new uic[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static uic valueOf(String str) {
        return (uic) Enum.valueOf(uic.class, str);
    }

    public static uic[] values() {
        return (uic[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
