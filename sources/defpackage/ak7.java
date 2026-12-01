package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class ak7 implements Closeable, k66 {
    public static final d23 e = new d23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final xl6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ak7(xl6 xl6Var, Executor executor) {
        this.b = xl6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        xl6Var.b.incrementAndGet();
        xl6Var.a(executor, xld.a, cancellationTokenSource.getToken()).addOnFailureListener(qcf.f);
    }

    public final synchronized Task c(jt5 jt5Var) {
        if (this.a.get()) {
            return Tasks.forException(new wj7("This detector is already closed!", 14));
        } else if (jt5Var.b >= 32 && jt5Var.c >= 32) {
            return this.b.a(this.d, new lpa(this, jt5Var), this.c.getToken());
        } else {
            return Tasks.forException(new wj7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @lw7(b66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
