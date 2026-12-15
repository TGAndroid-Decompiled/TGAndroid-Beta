package defpackage;

import java.util.concurrent.Executor;
public final class hrf {
    public static final hrf d = new hrf();
    public final Runnable a;
    public final Executor b;
    public hrf c;

    public hrf() {
        this.a = null;
        this.b = null;
    }

    public hrf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
