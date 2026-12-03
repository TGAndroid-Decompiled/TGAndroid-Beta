package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class mcd implements eh0 {
    public final WeakReference a;
    public final no b;
    public final boolean c;

    public mcd(rcd rcdVar, no noVar, boolean z) {
        this.a = new WeakReference(rcdVar);
        this.b = noVar;
        this.c = z;
    }

    @Override
    public final void a(su2 su2Var) {
        boolean z;
        rcd rcdVar = (rcd) this.a.get();
        if (rcdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = rcdVar.b;
        if (Looper.myLooper() == rcdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        u2f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (rcdVar.i(0)) {
                if (!su2Var.c()) {
                    rcdVar.e(su2Var, this.b, this.c);
                }
                if (rcdVar.j()) {
                    rcdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
