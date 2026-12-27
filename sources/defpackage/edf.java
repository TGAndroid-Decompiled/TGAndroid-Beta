package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class edf implements yi0 {
    public final WeakReference a;
    public final zp b;
    public final boolean c;

    public edf(jdf jdfVar, zp zpVar, boolean z) {
        this.a = new WeakReference(jdfVar);
        this.b = zpVar;
        this.c = z;
    }

    @Override
    public final void a(nx2 nx2Var) {
        boolean z;
        jdf jdfVar = (jdf) this.a.get();
        if (jdfVar == null) {
            return;
        }
        ReentrantLock reentrantLock = jdfVar.b;
        if (Looper.myLooper() == jdfVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        g4h.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (jdfVar.k(0)) {
                if (!nx2Var.d()) {
                    jdfVar.e(nx2Var, this.b, this.c);
                }
                if (jdfVar.l()) {
                    jdfVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
