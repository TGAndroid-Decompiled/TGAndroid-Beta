package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class hq9 implements Executor {
    public final ExecutorService a;
    public final bf5 b;

    public hq9(ExecutorService executorService, bf5 bf5Var) {
        this.a = executorService;
        this.b = bf5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
