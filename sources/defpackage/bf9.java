package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class bf9 implements Executor {
    public final ExecutorService a;
    public final v95 b;

    public bf9(ExecutorService executorService, v95 v95Var) {
        this.a = executorService;
        this.b = v95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
