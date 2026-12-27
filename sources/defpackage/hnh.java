package defpackage;

import java.util.concurrent.Executor;
public final class hnh {
    public static final hnh d = new hnh();
    public final Runnable a;
    public final Executor b;
    public hnh c;

    public hnh() {
        this.a = null;
        this.b = null;
    }

    public hnh(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
