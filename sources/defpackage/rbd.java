package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class rbd implements a35, b35 {
    public final sbd a;

    public rbd(sbd sbdVar) {
        this.a = sbdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        sbd sbdVar = this.a;
        w1f.h(sbdVar.I);
        xpa xpaVar = sbdVar.w;
        w1f.h(xpaVar);
        xpaVar.B(new qbd(sbdVar));
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        boolean z;
        sbd sbdVar = this.a;
        ReentrantLock reentrantLock = sbdVar.b;
        reentrantLock.lock();
        try {
            if (sbdVar.x && !zt2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sbdVar.f();
                sbdVar.b();
            } else {
                sbdVar.g(zt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
