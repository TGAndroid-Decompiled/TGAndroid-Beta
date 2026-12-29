package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class io7 implements Closeable, ga6 {
    public static final r75 e = new r75("MobileVisionBase", "", (byte) 0);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final jq6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public io7(jq6 jq6Var, Executor executor) {
        this.b = jq6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) jq6Var.b).incrementAndGet();
        jq6Var.a(executor, ohg.a, cancellationTokenSource.getToken()).addOnFailureListener(yji.f);
    }

    @Override
    @k28(x96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(bx5 bx5Var) {
        if (this.a.get()) {
            return Tasks.forException(new eo7("This detector is already closed!", 14));
        } else if (bx5Var.b >= 32 && bx5Var.c >= 32) {
            return this.b.a(this.d, new sta(this, bx5Var), this.c.getToken());
        } else {
            return Tasks.forException(new eo7("InputImage width and height should be at least 32!", 3));
        }
    }
}
