package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class br9 implements Executor {
    public final ExecutorService a;
    public final ye5 b;

    public br9(ExecutorService executorService, ye5 ye5Var) {
        this.a = executorService;
        this.b = ye5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
