package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class obd implements z25, a35 {
    public final pbd a;

    public obd(pbd pbdVar) {
        this.a = pbdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        pbd pbdVar = this.a;
        t1f.h(pbdVar.I);
        upa upaVar = pbdVar.w;
        t1f.h(upaVar);
        upaVar.B(new nbd(pbdVar));
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        boolean z;
        pbd pbdVar = this.a;
        ReentrantLock reentrantLock = pbdVar.b;
        reentrantLock.lock();
        try {
            if (pbdVar.x && !zt2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                pbdVar.f();
                pbdVar.b();
            } else {
                pbdVar.g(zt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
