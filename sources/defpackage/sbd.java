package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class sbd implements z25, a35 {
    public final tbd a;

    public sbd(tbd tbdVar) {
        this.a = tbdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        tbd tbdVar = this.a;
        x1f.h(tbdVar.I);
        ypa ypaVar = tbdVar.w;
        x1f.h(ypaVar);
        ypaVar.B(new rbd(tbdVar));
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        boolean z;
        tbd tbdVar = this.a;
        ReentrantLock reentrantLock = tbdVar.b;
        reentrantLock.lock();
        try {
            if (tbdVar.x && !zt2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                tbdVar.f();
                tbdVar.b();
            } else {
                tbdVar.g(zt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
