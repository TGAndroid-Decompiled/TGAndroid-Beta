package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class o3g implements fi0 {
    public final WeakReference a;
    public final mp b;
    public final boolean c;

    public o3g(t3g t3gVar, mp mpVar, boolean z) {
        this.a = new WeakReference(t3gVar);
        this.b = mpVar;
        this.c = z;
    }

    @Override
    public final void a(vu2 vu2Var) {
        boolean z;
        t3g t3gVar = (t3g) this.a.get();
        if (t3gVar == null) {
            return;
        }
        ReentrantLock reentrantLock = t3gVar.b;
        if (Looper.myLooper() == t3gVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        dvh.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (t3gVar.j(0)) {
                if (!vu2Var.d()) {
                    t3gVar.c(vu2Var, this.b, this.c);
                }
                if (t3gVar.k()) {
                    t3gVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
