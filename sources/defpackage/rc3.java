package defpackage;

import java.util.concurrent.Executor;
public final class rc3 extends u64 implements Executor {
    public static final rc3 c = new xx2();
    public static final xx2 d;

    static {
        tgf tgfVar = tgf.c;
        int i = ekb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tgfVar.f(fbi.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(c44.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
