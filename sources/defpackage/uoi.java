package defpackage;

import java.util.concurrent.Executor;
public final class uoi {
    public static final uoi d = new uoi();
    public final Runnable a;
    public final Executor b;
    public uoi c;

    public uoi() {
        this.a = null;
        this.b = null;
    }

    public uoi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
