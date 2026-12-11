package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class vgd implements ce8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final de8 c;

    public vgd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, de8 de8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = de8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f5f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            f5f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.B(basePendingResult.j()));
            return;
        }
        this.b.setException(wzd.a(status));
    }
}
