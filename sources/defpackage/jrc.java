package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class jrc implements Executor {
    public static final jrc a;
    public static final Handler b;
    public static final jrc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new jrc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static jrc valueOf(String str) {
        return (jrc) Enum.valueOf(jrc.class, str);
    }

    public static jrc[] values() {
        return (jrc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
