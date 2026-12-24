package defpackage;

import java.util.concurrent.Executor;
public final class iv3 implements Executor {
    public static final iv3 a;
    public static final iv3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new iv3[]{r0};
    }

    public static iv3 valueOf(String str) {
        return (iv3) Enum.valueOf(iv3.class, str);
    }

    public static iv3[] values() {
        return (iv3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
