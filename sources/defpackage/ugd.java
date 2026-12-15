package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ugd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ugd(zgd zgdVar, ap apVar, boolean z) {
        this.a = new WeakReference(zgdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean z;
        zgd zgdVar = (zgd) this.a.get();
        if (zgdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = zgdVar.b;
        if (Looper.myLooper() == zgdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        j7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (zgdVar.i(0)) {
                if (!mv2Var.c()) {
                    zgdVar.d(mv2Var, this.b, this.c);
                }
                if (zgdVar.j()) {
                    zgdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
