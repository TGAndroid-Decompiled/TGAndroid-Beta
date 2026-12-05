package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class bed implements eh0 {
    public final WeakReference a;
    public final no b;
    public final boolean c;

    public bed(ged gedVar, no noVar, boolean z) {
        this.a = new WeakReference(gedVar);
        this.b = noVar;
        this.c = z;
    }

    @Override
    public final void a(su2 su2Var) {
        boolean z;
        ged gedVar = (ged) this.a.get();
        if (gedVar == null) {
            return;
        }
        ReentrantLock reentrantLock = gedVar.b;
        if (Looper.myLooper() == gedVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        n4f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (gedVar.i(0)) {
                if (!su2Var.c()) {
                    gedVar.e(su2Var, this.b, this.c);
                }
                if (gedVar.j()) {
                    gedVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
