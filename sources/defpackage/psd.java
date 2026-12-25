package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class psd implements bj0 {
    public final WeakReference a;
    public final bq b;
    public final boolean c;

    public psd(usd usdVar, bq bqVar, boolean z) {
        this.a = new WeakReference(usdVar);
        this.b = bqVar;
        this.c = z;
    }

    @Override
    public final void a(tx2 tx2Var) {
        boolean z;
        usd usdVar = (usd) this.a.get();
        if (usdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = usdVar.b;
        if (Looper.myLooper() == usdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        rjf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (usdVar.j(0)) {
                if (!tx2Var.d()) {
                    usdVar.f(tx2Var, this.b, this.c);
                }
                if (usdVar.k()) {
                    usdVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
