package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class chd implements le8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final me8 c;

    public chd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, me8 me8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = me8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            o5f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            o5f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.B(basePendingResult.j()));
            return;
        }
        this.b.setException(d0e.a(status));
    }
}
