package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ikd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ikd(nkd nkdVar, ap apVar, boolean z) {
        this.a = new WeakReference(nkdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(kv2 kv2Var) {
        boolean z;
        nkd nkdVar = (nkd) this.a.get();
        if (nkdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = nkdVar.b;
        if (Looper.myLooper() == nkdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        saf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (nkdVar.k(0)) {
                if (!kv2Var.d()) {
                    nkdVar.f(kv2Var, this.b, this.c);
                }
                if (nkdVar.l()) {
                    nkdVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
