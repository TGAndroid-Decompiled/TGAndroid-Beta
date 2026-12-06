package defpackage;

import java.util.concurrent.Executor;
public final class qwd {
    public static final qwd d = new qwd();
    public final Runnable a;
    public final Executor b;
    public qwd c;

    public qwd() {
        this.a = null;
        this.b = null;
    }

    public qwd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
