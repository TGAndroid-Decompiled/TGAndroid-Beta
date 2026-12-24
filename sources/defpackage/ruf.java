package defpackage;

import java.util.concurrent.Executor;
public final class ruf {
    public static final ruf d = new ruf();
    public final Runnable a;
    public final Executor b;
    public ruf c;

    public ruf() {
        this.a = null;
        this.b = null;
    }

    public ruf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
