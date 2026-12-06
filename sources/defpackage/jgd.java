package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class jgd implements gd8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final hd8 c;

    public jgd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, hd8 hd8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = hd8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            r4f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            r4f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.e0(basePendingResult.j()));
            return;
        }
        this.b.setException(kzd.a(status));
    }
}
