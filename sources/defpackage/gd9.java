package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class gd9 implements Executor {
    public final ExecutorService a;
    public final d85 b;

    public gd9(ExecutorService executorService, d85 d85Var) {
        this.a = executorService;
        this.b = d85Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
