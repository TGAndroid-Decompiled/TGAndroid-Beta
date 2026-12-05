package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class fl7 implements Closeable, o76 {
    public static final w23 e = new w23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final cn6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public fl7(cn6 cn6Var, Executor executor) {
        this.b = cn6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) cn6Var.b).incrementAndGet();
        cn6Var.a(executor, nod.a, cancellationTokenSource.getToken()).addOnFailureListener(fff.f);
    }

    public final synchronized Task c(lu5 lu5Var) {
        if (this.a.get()) {
            return Tasks.forException(new bl7("This detector is already closed!", 14));
        } else if (lu5Var.b >= 32 && lu5Var.c >= 32) {
            return this.b.a(this.d, new ira(this, lu5Var), this.c.getToken());
        } else {
            return Tasks.forException(new bl7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @ly7(f76.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
