package defpackage;

import java.util.concurrent.Executor;
public final class qyd implements Executor {
    public static final qyd a;
    public static final qyd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new qyd[]{r0};
    }

    public static qyd[] values() {
        return (qyd[]) b.clone();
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
