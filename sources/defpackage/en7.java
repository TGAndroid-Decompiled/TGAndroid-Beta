package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class en7 implements Closeable, w96 {
    public static final s33 e = new s33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final kp6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public en7(kp6 kp6Var, Executor executor) {
        this.b = kp6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) kp6Var.b).incrementAndGet();
        kp6Var.a(executor, grd.a, cancellationTokenSource.getToken()).addOnFailureListener(yhf.f);
    }

    public final synchronized Task c(sw5 sw5Var) {
        if (this.a.get()) {
            return Tasks.forException(new an7("This detector is already closed!", 14));
        } else if (sw5Var.b >= 32 && sw5Var.c >= 32) {
            return this.b.a(this.d, new vta(this, sw5Var), this.c.getToken());
        } else {
            return Tasks.forException(new an7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @m08(n96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
