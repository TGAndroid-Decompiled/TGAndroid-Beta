package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class sud implements mm8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final nm8 c;

    public sud(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, nm8 nm8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = nm8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            rjf.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            rjf.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.d(basePendingResult.j()));
            return;
        }
        this.b.setException(aee.a(status));
    }
}
