package defpackage;

import java.util.concurrent.Executor;
public final class awf {
    public final Executor a;
    public final Runnable b;

    public awf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
