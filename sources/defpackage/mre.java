package defpackage;

import java.util.concurrent.Executor;
public final class mre {
    public static final mre d = new mre(null, null);
    public final Runnable a;
    public final Executor b;
    public mre c;

    public mre(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
