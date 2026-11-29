package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class e9d implements gh0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public e9d(j9d j9dVar, ap apVar, boolean z) {
        this.a = new WeakReference(j9dVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(cu2 cu2Var) {
        boolean z;
        j9d j9dVar = (j9d) this.a.get();
        if (j9dVar == null) {
            return;
        }
        ReentrantLock reentrantLock = j9dVar.b;
        if (Looper.myLooper() == j9dVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        hze.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (j9dVar.i(0)) {
                if (!cu2Var.c()) {
                    j9dVar.e(cu2Var, this.b, this.c);
                }
                if (j9dVar.j()) {
                    j9dVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
