package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class nbd implements qg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public nbd(sbd sbdVar, yn ynVar, boolean z) {
        this.a = new WeakReference(sbdVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean z;
        sbd sbdVar = (sbd) this.a.get();
        if (sbdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = sbdVar.b;
        if (Looper.myLooper() == sbdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        w1f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (sbdVar.i(0)) {
                if (!zt2Var.c()) {
                    sbdVar.e(zt2Var, this.b, this.c);
                }
                if (sbdVar.j()) {
                    sbdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
