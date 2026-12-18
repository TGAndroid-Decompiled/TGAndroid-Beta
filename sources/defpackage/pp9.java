package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class pp9 implements Executor {
    public final ExecutorService a;
    public final wd5 b;

    public pp9(ExecutorService executorService, wd5 wd5Var) {
        this.a = executorService;
        this.b = wd5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
