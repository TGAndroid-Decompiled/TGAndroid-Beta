package defpackage;

import java.util.concurrent.Executor;
public final class du3 implements Executor {
    public static final du3 a;
    public static final du3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new du3[]{r0};
    }

    public static du3 valueOf(String str) {
        return (du3) Enum.valueOf(du3.class, str);
    }

    public static du3[] values() {
        return (du3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "DirectExecutor";
    }
}
