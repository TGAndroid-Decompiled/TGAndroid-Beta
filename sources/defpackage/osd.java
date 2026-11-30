package defpackage;

import java.util.concurrent.Executor;
public final class osd implements Executor {
    public static final osd a;
    public static final osd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new osd[]{r0};
    }

    public static osd[] values() {
        return (osd[]) b.clone();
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
