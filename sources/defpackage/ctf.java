package defpackage;

import java.util.concurrent.Executor;
public final class ctf {
    public final Executor a;
    public final Runnable b;

    public ctf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
