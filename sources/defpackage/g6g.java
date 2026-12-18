package defpackage;

import java.util.concurrent.Executor;
public final class g6g {
    public final Executor a;
    public final Runnable b;

    public g6g(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
