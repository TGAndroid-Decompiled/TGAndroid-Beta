package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class mdd implements xa8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final ya8 c;

    public mdd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, ya8 ya8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = ya8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            t1f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            t1f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.J(basePendingResult.j()));
            return;
        }
        this.b.setException(nwd.a(status));
    }
}
