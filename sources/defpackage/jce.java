package defpackage;

import java.util.concurrent.Executor;
public final class jce implements Executor {
    public static final jce a;
    public static final jce[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new jce[]{r0};
    }

    public static jce[] values() {
        return (jce[]) b.clone();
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
