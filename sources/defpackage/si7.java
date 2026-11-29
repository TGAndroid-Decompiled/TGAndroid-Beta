package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class si7 implements Closeable, e56 {
    public static final f23 e = new f23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final qk6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public si7(qk6 qk6Var, Executor executor) {
        this.b = qk6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        qk6Var.b.incrementAndGet();
        qk6Var.a(executor, ojd.a, cancellationTokenSource.getToken()).addOnFailureListener(iaf.f);
    }

    public final synchronized Task c(es5 es5Var) {
        if (this.a.get()) {
            return Tasks.forException(new oi7("This detector is already closed!", 14));
        } else if (es5Var.b >= 32 && es5Var.c >= 32) {
            return this.b.a(this.d, new gna(this, es5Var), this.c.getToken());
        } else {
            return Tasks.forException(new oi7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @ju7(v46.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
