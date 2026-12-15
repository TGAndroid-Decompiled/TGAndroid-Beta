package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ti9 implements Executor {
    public final ExecutorService a;
    public final j95 b;

    public ti9(ExecutorService executorService, j95 j95Var) {
        this.a = executorService;
        this.b = j95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
