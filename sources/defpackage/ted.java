package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ted implements ph0 {
    public final WeakReference a;
    public final zo b;
    public final boolean c;

    public ted(yed yedVar, zo zoVar, boolean z) {
        this.a = new WeakReference(yedVar);
        this.b = zoVar;
        this.c = z;
    }

    @Override
    public final void a(av2 av2Var) {
        boolean z;
        yed yedVar = (yed) this.a.get();
        if (yedVar == null) {
            return;
        }
        ReentrantLock reentrantLock = yedVar.b;
        if (Looper.myLooper() == yedVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        f5f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (yedVar.i(0)) {
                if (!av2Var.c()) {
                    yedVar.e(av2Var, this.b, this.c);
                }
                if (yedVar.j()) {
                    yedVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
