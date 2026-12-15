package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ni9 implements Executor {
    public final ExecutorService a;
    public final e95 b;

    public ni9(ExecutorService executorService, e95 e95Var) {
        this.a = executorService;
        this.b = e95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
