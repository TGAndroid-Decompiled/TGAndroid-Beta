package defpackage;

import java.util.concurrent.Executor;
public final class lti {
    public final Executor a;
    public final Runnable b;

    public lti(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
