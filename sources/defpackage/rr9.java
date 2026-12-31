package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rr9 implements Runnable {
    public final r9f[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final yjf d;
    public final d50 e;
    public final Handler f;

    public rr9(r9f[] r9fVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, yjf yjfVar, d50 d50Var, Handler handler) {
        this.a = r9fVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = yjfVar;
        this.e = d50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        r9f[] r9fVarArr = this.a;
        int i = 0;
        if (r9fVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    r9fVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                r9f r9fVar = r9fVarArr[0];
                r9fVar.getClass();
                if (Looper.myLooper() == r9fVar.k) {
                    dc3 dc3Var = r9fVar.o;
                    d50 d50Var = this.e;
                    if (dc3Var != null) {
                        i = dc3Var.b(d50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(d50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                une.b("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
