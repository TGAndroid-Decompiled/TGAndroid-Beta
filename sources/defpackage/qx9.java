package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class qx9 implements Runnable {
    public final h1f[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final ubf d;
    public final i50 e;
    public final Handler f;

    public qx9(h1f[] h1fVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, ubf ubfVar, i50 i50Var, Handler handler) {
        this.a = h1fVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = ubfVar;
        this.e = i50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        h1f[] h1fVarArr = this.a;
        int i = 0;
        if (h1fVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    h1fVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                h1f h1fVar = h1fVarArr[0];
                h1fVar.getClass();
                if (Looper.myLooper() == h1fVar.k) {
                    sd3 sd3Var = h1fVar.o;
                    i50 i50Var = this.e;
                    if (sd3Var != null) {
                        i = sd3Var.b(i50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(i50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                rfe.b("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
