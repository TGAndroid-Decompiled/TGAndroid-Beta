package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class lec implements Executor {
    public static final lec a;
    public static final Handler b;
    public static final lec[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new lec[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static lec valueOf(String str) {
        return (lec) Enum.valueOf(lec.class, str);
    }

    public static lec[] values() {
        return (lec[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
