package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class kmd implements yg8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final zg8 c;

    public kmd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, zg8 zg8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = zg8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            raf.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            raf.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.x(basePendingResult.j()));
            return;
        }
        this.b.setException(l5e.a(status));
    }
}
