package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class oj9 implements Executor {
    public final ExecutorService a;
    public final wa5 b;

    public oj9(ExecutorService executorService, wa5 wa5Var) {
        this.a = executorService;
        this.b = wa5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
