package defpackage;

import java.util.concurrent.Executor;
public final class ie3 extends v84 implements Executor {
    public static final ie3 c = new mz2();
    public static final mz2 d;

    static {
        p8f p8fVar = p8f.c;
        int i = prb.a;
        if (64 >= i) {
            i = 64;
        }
        d = p8fVar.f(y2i.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(a64.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
