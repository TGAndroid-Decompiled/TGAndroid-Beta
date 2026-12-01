package defpackage;

import java.util.concurrent.Executor;
public final class up3 implements Executor {
    public static final up3 a;
    public static final up3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new up3[]{r0};
    }

    public static up3 valueOf(String str) {
        return (up3) Enum.valueOf(up3.class, str);
    }

    public static up3[] values() {
        return (up3[]) b.clone();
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
