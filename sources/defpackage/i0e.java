package defpackage;

import java.util.concurrent.Executor;
public final class i0e implements Executor {
    public static final i0e a;
    public static final i0e[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new i0e[]{r0};
    }

    public static i0e[] values() {
        return (i0e[]) b.clone();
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
