package defpackage;

import java.util.concurrent.Executor;
public final class lwd {
    public static final lwd d = new lwd();
    public final Runnable a;
    public final Executor b;
    public lwd c;

    public lwd() {
        this.a = null;
        this.b = null;
    }

    public lwd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
