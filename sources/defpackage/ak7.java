package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class ak7 implements Closeable, j66 {
    public static final d23 e = new d23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final wl6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ak7(wl6 wl6Var, Executor executor) {
        this.b = wl6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        wl6Var.b.incrementAndGet();
        wl6Var.a(executor, yld.a, cancellationTokenSource.getToken()).addOnFailureListener(rcf.f);
    }

    public final synchronized Task c(it5 it5Var) {
        if (this.a.get()) {
            return Tasks.forException(new wj7("This detector is already closed!", 14));
        } else if (it5Var.b >= 32 && it5Var.c >= 32) {
            return this.b.a(this.d, new mpa(this, it5Var), this.c.getToken());
        } else {
            return Tasks.forException(new wj7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @mw7(a66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
