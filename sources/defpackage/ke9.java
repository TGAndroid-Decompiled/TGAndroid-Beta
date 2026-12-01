package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ke9 implements Executor {
    public final ExecutorService a;
    public final b95 b;

    public ke9(ExecutorService executorService, b95 b95Var) {
        this.a = executorService;
        this.b = b95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
