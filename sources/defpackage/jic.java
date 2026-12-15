package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class jic implements Executor {
    public static final jic a;
    public static final Handler b;
    public static final jic[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new jic[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static jic valueOf(String str) {
        return (jic) Enum.valueOf(jic.class, str);
    }

    public static jic[] values() {
        return (jic[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
