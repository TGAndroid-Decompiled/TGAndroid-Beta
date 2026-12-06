package defpackage;

import java.util.concurrent.Executor;
public final class rof {
    public static final rof d = new rof();
    public final Runnable a;
    public final Executor b;
    public rof c;

    public rof() {
        this.a = null;
        this.b = null;
    }

    public rof(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
