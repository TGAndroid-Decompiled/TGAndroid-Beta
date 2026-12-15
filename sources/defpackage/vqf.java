package defpackage;

import java.util.concurrent.Executor;
public final class vqf {
    public static final vqf d = new vqf();
    public final Runnable a;
    public final Executor b;
    public vqf c;

    public vqf() {
        this.a = null;
        this.b = null;
    }

    public vqf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
