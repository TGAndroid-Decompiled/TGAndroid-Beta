package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class em7 implements Closeable, y86 {
    public static final f33 e = new f33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final mo6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public em7(mo6 mo6Var, Executor executor) {
        this.b = mo6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) mo6Var.b).incrementAndGet();
        mo6Var.a(executor, epd.a, cancellationTokenSource.getToken()).addOnFailureListener(wff.f);
    }

    public final synchronized Task c(vv5 vv5Var) {
        if (this.a.get()) {
            return Tasks.forException(new am7("This detector is already closed!", 14));
        } else if (vv5Var.b >= 32 && vv5Var.c >= 32) {
            return this.b.a(this.d, new jsa(this, vv5Var), this.c.getToken());
        } else {
            return Tasks.forException(new am7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @kz7(p86.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}
