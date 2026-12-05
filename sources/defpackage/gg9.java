package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class gg9 implements Executor {
    public final ExecutorService a;
    public final ea5 b;

    public gg9(ExecutorService executorService, ea5 ea5Var) {
        this.a = executorService;
        this.b = ea5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
