package defpackage;

import java.util.concurrent.Executor;
public final class ds3 implements Executor {
    public static final ds3 a;
    public static final ds3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new ds3[]{r0};
    }

    public static ds3 valueOf(String str) {
        return (ds3) Enum.valueOf(ds3.class, str);
    }

    public static ds3[] values() {
        return (ds3[]) b.clone();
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
