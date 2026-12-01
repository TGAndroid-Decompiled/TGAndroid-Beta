package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class he9 implements Executor {
    public final ExecutorService a;
    public final a95 b;

    public he9(ExecutorService executorService, a95 a95Var) {
        this.a = executorService;
        this.b = a95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
