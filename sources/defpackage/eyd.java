package defpackage;

import java.util.concurrent.Executor;
public final class eyd implements Executor {
    public static final eyd a;
    public static final eyd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new eyd[]{r0};
    }

    public static eyd[] values() {
        return (eyd[]) b.clone();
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
