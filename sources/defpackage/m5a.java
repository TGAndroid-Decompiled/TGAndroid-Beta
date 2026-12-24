package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class m5a implements Runnable {
    public final ync[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final kyc d;
    public final z50 e;
    public final Handler f;

    public m5a(ync[] yncVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, kyc kycVar, z50 z50Var, Handler handler) {
        this.a = yncVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = kycVar;
        this.e = z50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        ync[] yncVarArr = this.a;
        int i = 0;
        if (yncVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    yncVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                ync yncVar = yncVarArr[0];
                yncVar.getClass();
                if (Looper.myLooper() == yncVar.k) {
                    wg3 wg3Var = yncVar.o;
                    z50 z50Var = this.e;
                    if (wg3Var != null) {
                        i = wg3Var.b(z50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(z50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                w5c.h("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
