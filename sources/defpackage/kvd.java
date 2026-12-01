package defpackage;

import java.util.concurrent.Executor;
public final class kvd implements Executor {
    public static final kvd a;
    public static final kvd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new kvd[]{r0};
    }

    public static kvd[] values() {
        return (kvd[]) b.clone();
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
