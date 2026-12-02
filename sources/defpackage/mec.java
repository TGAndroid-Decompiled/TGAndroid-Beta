package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class mec implements Executor {
    public static final mec a;
    public static final Handler b;
    public static final mec[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new mec[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static mec valueOf(String str) {
        return (mec) Enum.valueOf(mec.class, str);
    }

    public static mec[] values() {
        return (mec[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
