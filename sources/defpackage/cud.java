package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class cud implements ec5, fc5 {
    public final dud a;

    public cud(dud dudVar) {
        this.a = dudVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        dud dudVar = this.a;
        zkf.h(dudVar.L);
        t3b t3bVar = dudVar.w;
        zkf.h(t3bVar);
        t3bVar.B(new bud(dudVar));
    }

    @Override
    public final void onConnectionFailed(vx2 vx2Var) {
        boolean z;
        dud dudVar = this.a;
        ReentrantLock reentrantLock = dudVar.b;
        reentrantLock.lock();
        try {
            if (dudVar.x && !vx2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                dudVar.g();
                dudVar.a();
            } else {
                dudVar.h(vx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
