package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ku7 implements Closeable, mg6 {
    public static final j5 e = new j5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final dw6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ku7(dw6 dw6Var, Executor executor) {
        this.b = dw6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) dw6Var.b).incrementAndGet();
        dw6Var.a(executor, f4e.a, cancellationTokenSource.getToken()).addOnFailureListener(q6g.f);
    }

    @Override
    @o88(dg6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(x26 x26Var) {
        if (this.a.get()) {
            return Tasks.forException(new gu7("This detector is already closed!", 14));
        } else if (x26Var.b >= 32 && x26Var.c >= 32) {
            return this.b.a(this.d, new f3b(this, x26Var), this.c.getToken());
        } else {
            return Tasks.forException(new gu7("InputImage width and height should be at least 32!", 3));
        }
    }
}
