package defpackage;

import java.util.concurrent.Executor;
public final class nqf {
    public final Executor a;
    public final Runnable b;

    public nqf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
