package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class bf9 implements Executor {
    public final ExecutorService a;
    public final w95 b;

    public bf9(ExecutorService executorService, w95 w95Var) {
        this.a = executorService;
        this.b = w95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
