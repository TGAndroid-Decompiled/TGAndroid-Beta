package defpackage;

import java.util.concurrent.Executor;
public final class j7g {
    public final Executor a;
    public final Runnable b;

    public j7g(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
