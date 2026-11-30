package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class uad implements p88 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final q88 c;

    public uad(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, q88 q88Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = q88Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            vye.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            vye.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.J(basePendingResult.j()));
            return;
        }
        this.b.setException(ptd.a(status));
    }
}
