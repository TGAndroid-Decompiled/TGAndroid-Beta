package defpackage;

import java.util.concurrent.Executor;
public final class gg3 extends kb4 implements Executor {
    public static final gg3 c = new l13();
    public static final l13 d;

    static {
        usc uscVar = usc.c;
        int i = lzb.a;
        if (64 >= i) {
            i = 64;
        }
        d = uscVar.e(vlf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(o84.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
