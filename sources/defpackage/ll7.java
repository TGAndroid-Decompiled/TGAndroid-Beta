package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ll7 implements Closeable, t76 {
    public static final b33 e = new b33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final hn6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ll7(hn6 hn6Var, Executor executor) {
        this.b = hn6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) hn6Var.b).incrementAndGet();
        hn6Var.a(executor, sod.a, cancellationTokenSource.getToken()).addOnFailureListener(lff.f);
    }

    public final synchronized Task c(su5 su5Var) {
        if (this.a.get()) {
            return Tasks.forException(new hl7("This detector is already closed!", 14));
        } else if (su5Var.b >= 32 && su5Var.c >= 32) {
            return this.b.a(this.d, new vra(this, su5Var), this.c.getToken());
        } else {
            return Tasks.forException(new hl7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @sy7(k76.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
