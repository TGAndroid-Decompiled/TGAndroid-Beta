package defpackage;

import java.util.concurrent.Executor;
public final class jrf {
    public static final jrf d = new jrf();
    public final Runnable a;
    public final Executor b;
    public jrf c;

    public jrf() {
        this.a = null;
        this.b = null;
    }

    public jrf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
