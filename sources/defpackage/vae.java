package defpackage;

import java.util.concurrent.Executor;
public final class vae {
    public static final vae d = new vae();
    public final Runnable a;
    public final Executor b;
    public vae c;

    public vae() {
        this.a = null;
        this.b = null;
    }

    public vae(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
