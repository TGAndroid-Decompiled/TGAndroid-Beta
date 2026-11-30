package defpackage;

import java.util.concurrent.Executor;
public final class cc3 extends z54 implements Executor {
    public static final cc3 c = new ay2();
    public static final ay2 d;

    static {
        sdc sdcVar = sdc.c;
        int i = zkb.a;
        if (64 >= i) {
            i = 64;
        }
        d = sdcVar.e(i4f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(g34.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
