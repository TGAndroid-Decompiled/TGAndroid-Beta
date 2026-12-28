package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class n3f implements Executor {
    public static final n3f a;
    public static final Handler b;
    public static final n3f[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new n3f[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static n3f valueOf(String str) {
        return (n3f) Enum.valueOf(n3f.class, str);
    }

    public static n3f[] values() {
        return (n3f[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
