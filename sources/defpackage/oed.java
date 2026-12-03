package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class oed implements rb8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final sb8 c;

    public oed(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, sb8 sb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = sb8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            u2f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            u2f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.D(basePendingResult.j()));
            return;
        }
        this.b.setException(qxd.a(status));
    }
}
