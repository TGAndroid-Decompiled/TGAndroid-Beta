package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class lgd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public lgd(qgd qgdVar, ap apVar, boolean z) {
        this.a = new WeakReference(qgdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean z;
        qgd qgdVar = (qgd) this.a.get();
        if (qgdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = qgdVar.b;
        if (Looper.myLooper() == qgdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        z6f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (qgdVar.i(0)) {
                if (!mv2Var.c()) {
                    qgdVar.d(mv2Var, this.b, this.c);
                }
                if (qgdVar.j()) {
                    qgdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
