package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class bwd implements mn8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final nn8 c;

    public bwd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, nn8 nn8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = nn8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            zkf.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            zkf.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.a(basePendingResult.j()));
            return;
        }
        this.b.setException(efe.a(status));
    }
}
