package defpackage;

import java.util.concurrent.Executor;
public final class s0e implements Executor {
    public static final s0e a;
    public static final s0e[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new s0e[]{r0};
    }

    public static s0e[] values() {
        return (s0e[]) b.clone();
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
