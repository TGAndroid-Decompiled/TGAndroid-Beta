package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
public final class ozc {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final mzc d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    static {
        long j;
        if (swc.S()) {
            j = 5000;
        } else {
            j = 500;
        }
        h = (int) j;
    }

    public ozc(ExecutorService executorService, boolean z, mzc mzcVar) {
        this.b = executorService;
        this.c = executorService.submit((Callable) new Object());
        this.a = z;
        this.d = mzcVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.b.submit(new wqc((Object) this, false, (Object) new ih1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(jzc.a(exc, -9223372036854775807L));
        }
    }

    public final void c(nzc nzcVar) {
        if (d()) {
            try {
                nzcVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new yvc(this, nzcVar, (byte) 10)).get(h, TimeUnit.MILLISECONDS);
        } catch (RuntimeException | ExecutionException | TimeoutException e2) {
            b(e2);
        }
    }

    public final boolean d() {
        try {
            if (Thread.currentThread() != ((Thread) this.c.get(h, TimeUnit.MILLISECONDS))) {
                return false;
            }
            return true;
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            b(e2);
            return false;
        }
    }

    public final void e(nzc nzcVar) {
        tjf.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new wqc((Object) this, false, (Object) nzcVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (!this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                this.d.c(new jzc("Release timed out. OpenGL resources may not be cleaned up properly."));
            }
        }
    }

    public final void f(nzc nzcVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new wqc(this, z, nzcVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(nzc nzcVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(nzcVar);
            f(new Object(), true);
        }
    }

    public final void h() {
        try {
            tjf.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}
