package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class gbd implements a98 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final b98 c;

    public gbd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, b98 b98Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = b98Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            hze.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            hze.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.V(basePendingResult.j()));
            return;
        }
        this.b.setException(gud.a(status));
    }
}
