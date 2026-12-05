package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class dgd implements zc8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final ad8 c;

    public dgd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, ad8 ad8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = ad8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            n4f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            n4f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.D(basePendingResult.j()));
            return;
        }
        this.b.setException(gzd.a(status));
    }
}
