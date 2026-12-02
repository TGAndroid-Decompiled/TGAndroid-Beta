package defpackage;

import java.util.concurrent.Executor;
public final class kwd implements Executor {
    public static final kwd a;
    public static final kwd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new kwd[]{r0};
    }

    public static kwd[] values() {
        return (kwd[]) b.clone();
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
