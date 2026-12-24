package defpackage;

import java.util.concurrent.Executor;
public final class kh3 extends qc4 implements Executor {
    public static final kh3 c = new n23();
    public static final n23 d;

    static {
        cvc cvcVar = cvc.c;
        int i = n1c.a;
        if (64 >= i) {
            i = 64;
        }
        d = cvcVar.f(iof.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(v94.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
