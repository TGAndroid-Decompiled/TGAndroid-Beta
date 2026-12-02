package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ncd implements dh0 {
    public final WeakReference a;
    public final mo b;
    public final boolean c;

    public ncd(scd scdVar, mo moVar, boolean z) {
        this.a = new WeakReference(scdVar);
        this.b = moVar;
        this.c = z;
    }

    @Override
    public final void a(ru2 ru2Var) {
        boolean z;
        scd scdVar = (scd) this.a.get();
        if (scdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = scdVar.b;
        if (Looper.myLooper() == scdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        v2f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (scdVar.i(0)) {
                if (!ru2Var.c()) {
                    scdVar.e(ru2Var, this.b, this.c);
                }
                if (scdVar.j()) {
                    scdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
