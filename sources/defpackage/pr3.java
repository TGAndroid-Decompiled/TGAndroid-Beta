package defpackage;

import java.util.concurrent.Executor;
public final class pr3 implements Executor {
    public static final pr3 a;
    public static final pr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new pr3[]{r0};
    }

    public static pr3 valueOf(String str) {
        return (pr3) Enum.valueOf(pr3.class, str);
    }

    public static pr3[] values() {
        return (pr3[]) b.clone();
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
