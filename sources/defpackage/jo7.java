package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class jo7 implements Closeable, la6 {
    public static final oh3 e = new oh3("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final bq6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public jo7(bq6 bq6Var, Executor executor) {
        this.b = bq6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) bq6Var.b).incrementAndGet();
        bq6Var.a(executor, sud.a, cancellationTokenSource.getToken()).addOnFailureListener(klf.f);
    }

    @Override
    @c28(ca6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }

    public final synchronized Task d(fx5 fx5Var) {
        if (this.a.get()) {
            return Tasks.forException(new fo7("This detector is already closed!", 14));
        } else if (fx5Var.b >= 32 && fx5Var.c >= 32) {
            return this.b.a(this.d, new pva(this, fx5Var), this.c.getToken());
        } else {
            return Tasks.forException(new fo7("InputImage width and height should be at least 32!", 3));
        }
    }
}
