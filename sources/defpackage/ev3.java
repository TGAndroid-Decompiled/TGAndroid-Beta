package defpackage;

import java.util.concurrent.Executor;
public final class ev3 implements Executor {
    public static final ev3 a;
    public static final ev3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new ev3[]{r0};
    }

    public static ev3 valueOf(String str) {
        return (ev3) Enum.valueOf(ev3.class, str);
    }

    public static ev3[] values() {
        return (ev3[]) b.clone();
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
