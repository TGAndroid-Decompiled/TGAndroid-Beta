package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class hr9 implements Executor {
    public final ExecutorService a;
    public final ff5 b;

    public hr9(ExecutorService executorService, ff5 ff5Var) {
        this.a = executorService;
        this.b = ff5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
