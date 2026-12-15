package defpackage;

import java.util.concurrent.Executor;
public final class or3 implements Executor {
    public static final or3 a;
    public static final or3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new or3[]{r0};
    }

    public static or3 valueOf(String str) {
        return (or3) Enum.valueOf(or3.class, str);
    }

    public static or3[] values() {
        return (or3[]) b.clone();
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
