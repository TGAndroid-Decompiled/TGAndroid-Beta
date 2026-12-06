package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class hed implements ih0 {
    public final WeakReference a;
    public final so b;
    public final boolean c;

    public hed(med medVar, so soVar, boolean z) {
        this.a = new WeakReference(medVar);
        this.b = soVar;
        this.c = z;
    }

    @Override
    public final void a(wu2 wu2Var) {
        boolean z;
        med medVar = (med) this.a.get();
        if (medVar == null) {
            return;
        }
        ReentrantLock reentrantLock = medVar.b;
        if (Looper.myLooper() == medVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        r4f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (medVar.j(0)) {
                if (!wu2Var.c()) {
                    medVar.e(wu2Var, this.b, this.c);
                }
                if (medVar.k()) {
                    medVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
