package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class afd implements oh0 {
    public final WeakReference a;
    public final zo b;
    public final boolean c;

    public afd(ffd ffdVar, zo zoVar, boolean z) {
        this.a = new WeakReference(ffdVar);
        this.b = zoVar;
        this.c = z;
    }

    @Override
    public final void a(bv2 bv2Var) {
        boolean z;
        ffd ffdVar = (ffd) this.a.get();
        if (ffdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = ffdVar.b;
        if (Looper.myLooper() == ffdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        o5f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (ffdVar.i(0)) {
                if (!bv2Var.c()) {
                    ffdVar.e(bv2Var, this.b, this.c);
                }
                if (ffdVar.j()) {
                    ffdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
