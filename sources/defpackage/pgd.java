package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class pgd implements d65, e65 {
    public final qgd a;

    public pgd(qgd qgdVar) {
        this.a = qgdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        qgd qgdVar = this.a;
        z6f.h(qgdVar.I);
        fua fuaVar = qgdVar.w;
        z6f.h(fuaVar);
        fuaVar.B(new ogd(qgdVar));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        boolean z;
        qgd qgdVar = this.a;
        ReentrantLock reentrantLock = qgdVar.b;
        reentrantLock.lock();
        try {
            if (qgdVar.x && !mv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                qgdVar.e();
                qgdVar.b();
            } else {
                qgdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
