package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class l9g implements wg8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final xg8 c;

    public l9g(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, xg8 xg8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = xg8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ryh.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            ryh.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.f(basePendingResult.j()));
            return;
        }
        this.b.setException(rsg.a(status));
    }
}
