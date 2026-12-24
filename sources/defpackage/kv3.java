package defpackage;

import java.util.concurrent.Executor;
public final class kv3 implements Executor {
    public static final kv3 a;
    public static final kv3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new kv3[]{r0};
    }

    public static kv3 valueOf(String str) {
        return (kv3) Enum.valueOf(kv3.class, str);
    }

    public static kv3[] values() {
        return (kv3[]) b.clone();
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
