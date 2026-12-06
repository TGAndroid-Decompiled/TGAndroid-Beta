package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class qg9 implements Executor {
    public final ExecutorService a;
    public final ka5 b;

    public qg9(ExecutorService executorService, ka5 ka5Var) {
        this.a = executorService;
        this.b = ka5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
