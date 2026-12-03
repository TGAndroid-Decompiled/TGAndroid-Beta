package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class tk7 implements Closeable, d76 {
    public static final w23 e = new w23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final qm6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public tk7(qm6 qm6Var, Executor executor) {
        this.b = qm6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) qm6Var.b).incrementAndGet();
        qm6Var.a(executor, xmd.a, cancellationTokenSource.getToken()).addOnFailureListener(qdf.f);
    }

    public final synchronized Task c(cu5 cu5Var) {
        if (this.a.get()) {
            return Tasks.forException(new pk7("This detector is already closed!", 14));
        } else if (cu5Var.b >= 32 && cu5Var.c >= 32) {
            return this.b.a(this.d, new aqa(this, cu5Var), this.c.getToken());
        } else {
            return Tasks.forException(new pk7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @bx7(u66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
