package defpackage;

import java.util.concurrent.Executor;
public final class qq3 implements Executor {
    public static final qq3 a;
    public static final qq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new qq3[]{r0};
    }

    public static qq3 valueOf(String str) {
        return (qq3) Enum.valueOf(qq3.class, str);
    }

    public static qq3[] values() {
        return (qq3[]) b.clone();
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
