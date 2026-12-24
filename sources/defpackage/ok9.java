package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class ok9 implements Executor {
    public final ExecutorService a;
    public final ad5 b;

    public ok9(ExecutorService executorService, ad5 ad5Var) {
        this.a = executorService;
        this.b = ad5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
