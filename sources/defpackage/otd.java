package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class otd implements am8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final bm8 c;

    public otd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, bm8 bm8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = bm8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            mif.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            mif.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.d(basePendingResult.j()));
            return;
        }
        this.b.setException(nce.a(status));
    }
}
