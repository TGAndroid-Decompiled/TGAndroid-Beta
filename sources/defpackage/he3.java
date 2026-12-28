package defpackage;

import java.util.concurrent.Executor;
public final class he3 extends u84 implements Executor {
    public static final he3 c = new kz2();
    public static final kz2 d;

    static {
        x4f x4fVar = x4f.c;
        int i = ipb.a;
        if (64 >= i) {
            i = 64;
        }
        d = x4fVar.f(izh.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(z54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
