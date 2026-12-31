package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ck7 implements Closeable, v66 {
    public static final k5 e = new k5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final sm6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ck7(sm6 sm6Var, Executor executor) {
        this.b = sm6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) sm6Var.b).incrementAndGet();
        sm6Var.a(executor, dpg.a, cancellationTokenSource.getToken()).addOnFailureListener(jri.f);
    }

    @Override
    @cy7(m66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(rt5 rt5Var) {
        if (this.a.get()) {
            return Tasks.forException(new yj7("This detector is already closed!", 14));
        } else if (rt5Var.b >= 32 && rt5Var.c >= 32) {
            return this.b.a(this.d, new ana(this, rt5Var), this.c.getToken());
        } else {
            return Tasks.forException(new yj7("InputImage width and height should be at least 32!", 3));
        }
    }
}
