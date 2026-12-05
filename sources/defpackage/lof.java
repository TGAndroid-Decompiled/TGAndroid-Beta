package defpackage;

import java.util.concurrent.Executor;
public final class lof {
    public static final lof d = new lof();
    public final Runnable a;
    public final Executor b;
    public lof c;

    public lof() {
        this.a = null;
        this.b = null;
    }

    public lof(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
