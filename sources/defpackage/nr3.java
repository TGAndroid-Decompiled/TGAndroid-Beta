package defpackage;

import java.util.concurrent.Executor;
public final class nr3 implements Executor {
    public static final nr3 a;
    public static final nr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new nr3[]{r0};
    }

    public static nr3 valueOf(String str) {
        return (nr3) Enum.valueOf(nr3.class, str);
    }

    public static nr3[] values() {
        return (nr3[]) b.clone();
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
