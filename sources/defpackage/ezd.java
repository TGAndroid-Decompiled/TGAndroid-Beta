package defpackage;

import java.util.concurrent.Executor;
public final class ezd {
    public static final ezd d = new ezd();
    public final Runnable a;
    public final Executor b;
    public ezd c;

    public ezd() {
        this.a = null;
        this.b = null;
    }

    public ezd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
