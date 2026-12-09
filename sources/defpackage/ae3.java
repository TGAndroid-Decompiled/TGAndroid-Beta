package defpackage;

import java.util.concurrent.Executor;
public final class ae3 extends x74 implements Executor {
    public static final ae3 c = new wz2();
    public static final wz2 d;

    static {
        kic kicVar = kic.c;
        int i = ppb.a;
        if (64 >= i) {
            i = 64;
        }
        d = kicVar.e(e9f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(g54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
