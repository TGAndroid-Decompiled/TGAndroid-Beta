package defpackage;

import java.util.concurrent.Executor;
public final class g4e implements Executor {
    public static final g4e a;
    public static final g4e[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new g4e[]{r0};
    }

    public static g4e[] values() {
        return (g4e[]) b.clone();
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
