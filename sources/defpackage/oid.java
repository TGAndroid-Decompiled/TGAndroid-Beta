package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class oid implements ef8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final ff8 c;

    public oid(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, ff8 ff8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = ff8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            z6f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            z6f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.w(basePendingResult.j()));
            return;
        }
        this.b.setException(p1e.a(status));
    }
}
