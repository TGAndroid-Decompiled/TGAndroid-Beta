package defpackage;

import java.util.concurrent.Executor;
public final class frf {
    public static final frf d = new frf();
    public final Runnable a;
    public final Executor b;
    public frf c;

    public frf() {
        this.a = null;
        this.b = null;
    }

    public frf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
