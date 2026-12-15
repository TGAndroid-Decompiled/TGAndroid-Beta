package defpackage;

import java.util.concurrent.Executor;
public final class me3 extends n84 implements Executor {
    public static final me3 c = new g03();
    public static final g03 d;

    static {
        ekc ekcVar = ekc.c;
        int i = jrb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ekcVar.e(dbf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(v54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
