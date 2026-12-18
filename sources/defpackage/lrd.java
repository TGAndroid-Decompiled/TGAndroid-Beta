package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class lrd implements bi0 {
    public final WeakReference a;
    public final bp b;
    public final boolean c;

    public lrd(qrd qrdVar, bp bpVar, boolean z) {
        this.a = new WeakReference(qrdVar);
        this.b = bpVar;
        this.c = z;
    }

    @Override
    public final void a(sw2 sw2Var) {
        boolean z;
        qrd qrdVar = (qrd) this.a.get();
        if (qrdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = qrdVar.b;
        if (Looper.myLooper() == qrdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        mif.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (qrdVar.j(0)) {
                if (!sw2Var.c()) {
                    qrdVar.f(sw2Var, this.b, this.c);
                }
                if (qrdVar.k()) {
                    qrdVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
