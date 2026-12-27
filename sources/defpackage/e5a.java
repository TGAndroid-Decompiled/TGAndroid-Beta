package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class e5a implements Runnable {
    public final c7e[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final qhe d;
    public final x50 e;
    public final Handler f;

    public e5a(c7e[] c7eVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, qhe qheVar, x50 x50Var, Handler handler) {
        this.a = c7eVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = qheVar;
        this.e = x50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        c7e[] c7eVarArr = this.a;
        int i = 0;
        if (c7eVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    c7eVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                c7e c7eVar = c7eVarArr[0];
                c7eVar.getClass();
                if (Looper.myLooper() == c7eVar.k) {
                    og3 og3Var = c7eVar.o;
                    x50 x50Var = this.e;
                    if (og3Var != null) {
                        i = og3Var.b(x50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(x50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                dld.b("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
