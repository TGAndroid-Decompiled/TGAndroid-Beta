package defpackage;

import java.util.concurrent.Executor;
public final class u0e implements Executor {
    public static final u0e a;
    public static final u0e[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new u0e[]{r0};
    }

    public static u0e[] values() {
        return (u0e[]) b.clone();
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
