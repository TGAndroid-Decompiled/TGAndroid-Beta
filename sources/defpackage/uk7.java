package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class uk7 implements Closeable, f76 {
    public static final x23 e = new x23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final sm6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public uk7(sm6 sm6Var, Executor executor) {
        this.b = sm6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) sm6Var.b).incrementAndGet();
        sm6Var.a(executor, xmd.a, cancellationTokenSource.getToken()).addOnFailureListener(qdf.f);
    }

    public final synchronized Task c(eu5 eu5Var) {
        if (this.a.get()) {
            return Tasks.forException(new qk7("This detector is already closed!", 14));
        } else if (eu5Var.b >= 32 && eu5Var.c >= 32) {
            return this.b.a(this.d, new bqa(this, eu5Var), this.c.getToken());
        } else {
            return Tasks.forException(new qk7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @cx7(w66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
