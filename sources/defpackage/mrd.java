package defpackage;

import java.util.concurrent.Executor;
public final class mrd {
    public static final mrd d = new mrd();
    public final Runnable a;
    public final Executor b;
    public mrd c;

    public mrd() {
        this.a = null;
        this.b = null;
    }

    public mrd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
