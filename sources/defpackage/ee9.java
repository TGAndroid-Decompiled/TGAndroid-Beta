package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ee9 implements Executor {
    public final ExecutorService a;
    public final c85 b;

    public ee9(ExecutorService executorService, c85 c85Var) {
        this.a = executorService;
        this.b = c85Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
