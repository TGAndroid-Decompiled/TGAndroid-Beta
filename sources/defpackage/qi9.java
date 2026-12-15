package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class qi9 implements Executor {
    public final ExecutorService a;
    public final g95 b;

    public qi9(ExecutorService executorService, g95 g95Var) {
        this.a = executorService;
        this.b = g95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
