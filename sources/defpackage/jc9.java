package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class jc9 implements Executor {
    public final ExecutorService a;
    public final no5 b;

    public jc9(ExecutorService executorService, no5 no5Var) {
        this.a = executorService;
        this.b = no5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
