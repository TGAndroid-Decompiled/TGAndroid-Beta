package defpackage;

import java.util.concurrent.Executor;
public final class u4f {
    public static final u4f d = new u4f(null, null);
    public final Runnable a;
    public final Executor b;
    public u4f c;

    public u4f(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
