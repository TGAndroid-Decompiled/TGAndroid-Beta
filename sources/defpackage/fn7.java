package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class fn7 implements Closeable, x96 {
    public static final s33 e = new s33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final lp6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public fn7(lp6 lp6Var, Executor executor) {
        this.b = lp6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) lp6Var.b).incrementAndGet();
        lp6Var.a(executor, ird.a, cancellationTokenSource.getToken()).addOnFailureListener(aif.f);
    }

    public final synchronized Task c(tw5 tw5Var) {
        if (this.a.get()) {
            return Tasks.forException(new bn7("This detector is already closed!", 14));
        } else if (tw5Var.b >= 32 && tw5Var.c >= 32) {
            return this.b.a(this.d, new wta(this, tw5Var), this.c.getToken());
        } else {
            return Tasks.forException(new bn7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @n08(o96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
