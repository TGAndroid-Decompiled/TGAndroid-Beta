package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class l4a implements Runnable {
    public final qmc[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final cxc d;
    public final z50 e;
    public final Handler f;

    public l4a(qmc[] qmcVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, cxc cxcVar, z50 z50Var, Handler handler) {
        this.a = qmcVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = cxcVar;
        this.e = z50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        qmc[] qmcVarArr = this.a;
        int i = 0;
        if (qmcVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    qmcVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                qmc qmcVar = qmcVarArr[0];
                qmcVar.getClass();
                if (Looper.myLooper() == qmcVar.k) {
                    ug3 ug3Var = qmcVar.o;
                    z50 z50Var = this.e;
                    if (ug3Var != null) {
                        i = ug3Var.b(z50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(z50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                qac.g("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
