package defpackage;

import java.util.concurrent.Executor;
public final class jhi {
    public static final jhi d = new jhi();
    public final Runnable a;
    public final Executor b;
    public jhi c;

    public jhi() {
        this.a = null;
        this.b = null;
    }

    public jhi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
