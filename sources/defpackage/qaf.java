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
public final class qaf {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final oaf d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    static {
        long j;
        if (t7f.S()) {
            j = 5000;
        } else {
            j = 500;
        }
        h = (int) j;
    }

    public qaf(ExecutorService executorService, boolean z, oaf oafVar) {
        this.b = executorService;
        this.c = executorService.submit((Callable) new Object());
        this.a = z;
        this.d = oafVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.b.submit(new c2f((Object) this, false, (Object) new vf1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.d(laf.a(exc, -9223372036854775807L));
        }
    }

    public final void c(paf pafVar) {
        if (d()) {
            try {
                pafVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new g7f(this, pafVar, (byte) 9)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(paf pafVar) {
        evh.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new c2f((Object) this, false, (Object) pafVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (!this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                this.d.d(new laf("Release timed out. OpenGL resources may not be cleaned up properly."));
            }
        }
    }

    public final void f(paf pafVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new c2f(this, z, pafVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(paf pafVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(pafVar);
            f(new Object(), true);
        }
    }

    public final void h() {
        try {
            evh.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}
