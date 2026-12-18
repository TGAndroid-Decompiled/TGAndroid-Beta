package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class prd implements wa5, xa5 {
    public final qrd a;

    public prd(qrd qrdVar) {
        this.a = qrdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        qrd qrdVar = this.a;
        mif.h(qrdVar.L);
        f2b f2bVar = qrdVar.w;
        mif.h(f2bVar);
        f2bVar.B(new ord(qrdVar));
    }

    @Override
    public final void onConnectionFailed(sw2 sw2Var) {
        boolean z;
        qrd qrdVar = this.a;
        ReentrantLock reentrantLock = qrdVar.b;
        reentrantLock.lock();
        try {
            if (qrdVar.x && !sw2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                qrdVar.g();
                qrdVar.c();
            } else {
                qrdVar.h(sw2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
