package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class lh9 implements Executor {
    public final ExecutorService a;
    public final pb5 b;

    public lh9(ExecutorService executorService, pb5 pb5Var) {
        this.a = executorService;
        this.b = pb5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
