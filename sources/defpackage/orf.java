package defpackage;

import java.util.concurrent.Executor;
public final class orf {
    public final Executor a;
    public final Runnable b;

    public orf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
