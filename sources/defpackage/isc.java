package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class isc implements Executor {
    public static final isc a;
    public static final Handler b;
    public static final isc[] c;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        c = new isc[]{r0};
        b = new Handler(Looper.getMainLooper());
    }

    public static isc valueOf(String str) {
        return (isc) Enum.valueOf(isc.class, str);
    }

    public static isc[] values() {
        return (isc[]) c.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
