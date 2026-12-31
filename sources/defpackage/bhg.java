package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class bhg implements ac8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final bc8 c;

    public bhg(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, bc8 bc8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = bc8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            z6i.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            z6i.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.e(basePendingResult.j()));
            return;
        }
        this.b.setException(j0h.a(status));
    }
}
