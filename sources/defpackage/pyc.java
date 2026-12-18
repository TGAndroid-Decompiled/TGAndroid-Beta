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
public final class pyc {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final nyc d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    static {
        long j;
        if (ovc.S()) {
            j = 5000;
        } else {
            j = 500;
        }
        h = (int) j;
    }

    public pyc(ExecutorService executorService, boolean z, nyc nycVar) {
        this.b = executorService;
        this.c = executorService.submit((Callable) new Object());
        this.a = z;
        this.d = nycVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.b.submit(new txc((Object) this, false, (Object) new mg1(this, countDownLatch, (byte) 6), (byte) 1));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(kyc.a(exc, -9223372036854775807L));
        }
    }

    public final void c(oyc oycVar) {
        if (d()) {
            try {
                oycVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new gyc(this, oycVar, (byte) 1)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(oyc oycVar) {
        nif.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new txc((Object) this, false, (Object) oycVar, (byte) 1));
        if (this.a) {
            this.b.shutdown();
            if (!this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                this.d.c(new kyc("Release timed out. OpenGL resources may not be cleaned up properly."));
            }
        }
    }

    public final void f(oyc oycVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new txc(this, z, oycVar, (byte) 1));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(oyc oycVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(oycVar);
            f(new Object(), true);
        }
    }

    public final void h() {
        try {
            nif.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}
