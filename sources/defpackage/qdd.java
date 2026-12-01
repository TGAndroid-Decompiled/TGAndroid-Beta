package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class qdd implements bb8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final cb8 c;

    public qdd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, cb8 cb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = cb8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            x1f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            x1f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.J(basePendingResult.j()));
            return;
        }
        this.b.setException(rwd.a(status));
    }
}
