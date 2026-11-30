package defpackage;

import java.util.concurrent.Executor;
public final class bp3 implements Executor {
    public static final bp3 a;
    public static final bp3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new bp3[]{r0};
    }

    public static bp3 valueOf(String str) {
        return (bp3) Enum.valueOf(bp3.class, str);
    }

    public static bp3[] values() {
        return (bp3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "DirectExecutor";
    }
}
