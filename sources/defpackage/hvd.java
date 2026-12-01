package defpackage;

import java.util.concurrent.Executor;
public final class hvd implements Executor {
    public static final hvd a;
    public static final hvd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new hvd[]{r0};
    }

    public static hvd[] values() {
        return (hvd[]) b.clone();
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
