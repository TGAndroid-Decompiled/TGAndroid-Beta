package defpackage;

import java.util.concurrent.Executor;
public final class pd3 extends p74 implements Executor {
    public static final pd3 c = new mz2();
    public static final mz2 d;

    static {
        tfc tfcVar = tfc.c;
        int i = xmb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tfcVar.e(l6f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(x44.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
