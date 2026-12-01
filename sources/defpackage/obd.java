package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class obd implements qg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public obd(tbd tbdVar, yn ynVar, boolean z) {
        this.a = new WeakReference(tbdVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean z;
        tbd tbdVar = (tbd) this.a.get();
        if (tbdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = tbdVar.b;
        if (Looper.myLooper() == tbdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        x1f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (tbdVar.i(0)) {
                if (!zt2Var.c()) {
                    tbdVar.e(zt2Var, this.b, this.c);
                }
                if (tbdVar.j()) {
                    tbdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
