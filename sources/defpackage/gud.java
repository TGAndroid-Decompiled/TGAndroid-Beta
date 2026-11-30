package defpackage;

import java.util.concurrent.Executor;
public final class gud implements Executor {
    public static final gud a;
    public static final gud[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new gud[]{r0};
    }

    public static gud[] values() {
        return (gud[]) b.clone();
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
