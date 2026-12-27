package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class hff implements in8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final jn8 c;

    public hff(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, jn8 jn8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = jn8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            g4h.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            g4h.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.a(basePendingResult.j()));
            return;
        }
        this.b.setException(pyf.a(status));
    }
}
