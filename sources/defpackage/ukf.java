package defpackage;

import java.util.concurrent.Executor;
public final class ukf {
    public static final ukf d = new ukf();
    public final Runnable a;
    public final Executor b;
    public ukf c;

    public ukf() {
        this.a = null;
        this.b = null;
    }

    public ukf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
