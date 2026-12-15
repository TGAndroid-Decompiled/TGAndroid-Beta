package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ri9 implements Executor {
    public final ExecutorService a;
    public final h95 b;

    public ri9(ExecutorService executorService, h95 h95Var) {
        this.a = executorService;
        this.b = h95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
