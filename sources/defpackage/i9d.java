package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class i9d implements c25, d25 {
    public final j9d a;

    public i9d(j9d j9dVar) {
        this.a = j9dVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        j9d j9dVar = this.a;
        hze.h(j9dVar.I);
        sna snaVar = j9dVar.w;
        hze.h(snaVar);
        snaVar.B(new h9d(j9dVar));
    }

    @Override
    public final void onConnectionFailed(cu2 cu2Var) {
        boolean z;
        j9d j9dVar = this.a;
        ReentrantLock reentrantLock = j9dVar.b;
        reentrantLock.lock();
        try {
            if (j9dVar.x && !cu2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                j9dVar.f();
                j9dVar.b();
            } else {
                j9dVar.g(cu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
