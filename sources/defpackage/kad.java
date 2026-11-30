package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class kad implements fg0 {
    public final WeakReference a;
    public final zn b;
    public final boolean c;

    public kad(pad padVar, zn znVar, boolean z) {
        this.a = new WeakReference(padVar);
        this.b = znVar;
        this.c = z;
    }

    @Override
    public final void a(gt2 gt2Var) {
        boolean z;
        pad padVar = (pad) this.a.get();
        if (padVar == null) {
            return;
        }
        ReentrantLock reentrantLock = padVar.b;
        if (Looper.myLooper() == padVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        r0f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (padVar.i(0)) {
                if (!gt2Var.c()) {
                    padVar.e(gt2Var, this.b, this.c);
                }
                if (padVar.j()) {
                    padVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
