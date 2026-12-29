package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class f7f implements Executor {
    public static final f7f a;
    public static final Handler b;
    public static final f7f[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new f7f[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static f7f valueOf(String str) {
        return (f7f) Enum.valueOf(f7f.class, str);
    }

    public static f7f[] values() {
        return (f7f[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
