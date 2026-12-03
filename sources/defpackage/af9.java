package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class af9 implements Executor {
    public final ExecutorService a;
    public final u95 b;

    public af9(ExecutorService executorService, u95 u95Var) {
        this.a = executorService;
        this.b = u95Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
