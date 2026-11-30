package defpackage;

import java.util.concurrent.Executor;
public final class ard {
    public static final ard d = new ard();
    public final Runnable a;
    public final Executor b;
    public ard c;

    public ard() {
        this.a = null;
        this.b = null;
    }

    public ard(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
