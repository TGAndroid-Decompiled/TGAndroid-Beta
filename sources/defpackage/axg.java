package defpackage;

import java.util.concurrent.Executor;
public final class axg {
    public static final axg d = new axg();
    public final Runnable a;
    public final Executor b;
    public axg c;

    public axg() {
        this.a = null;
        this.b = null;
    }

    public axg(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
