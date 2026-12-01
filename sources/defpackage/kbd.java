package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class kbd implements qg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public kbd(pbd pbdVar, yn ynVar, boolean z) {
        this.a = new WeakReference(pbdVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean z;
        pbd pbdVar = (pbd) this.a.get();
        if (pbdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = pbdVar.b;
        if (Looper.myLooper() == pbdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        t1f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (pbdVar.i(0)) {
                if (!zt2Var.c()) {
                    pbdVar.e(zt2Var, this.b, this.c);
                }
                if (pbdVar.j()) {
                    pbdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
