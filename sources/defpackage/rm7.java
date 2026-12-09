package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class rm7 implements Closeable, a96 {
    public static final h33 e = new h33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final no6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public rm7(no6 no6Var, Executor executor) {
        this.b = no6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) no6Var.b).incrementAndGet();
        no6Var.a(executor, lpd.a, cancellationTokenSource.getToken()).addOnFailureListener(egf.f);
    }

    public final synchronized Task c(wv5 wv5Var) {
        if (this.a.get()) {
            return Tasks.forException(new nm7("This detector is already closed!", 14));
        } else if (wv5Var.b >= 32 && wv5Var.c >= 32) {
            return this.b.a(this.d, new rsa(this, wv5Var), this.c.getToken());
        } else {
            return Tasks.forException(new nm7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @xz7(r86.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
