package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class qcd implements t35, u35 {
    public final rcd a;

    public qcd(rcd rcdVar) {
        this.a = rcdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        rcd rcdVar = this.a;
        u2f.h(rcdVar.I);
        nqa nqaVar = rcdVar.w;
        u2f.h(nqaVar);
        nqaVar.B(new pcd(rcdVar));
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        boolean z;
        rcd rcdVar = this.a;
        ReentrantLock reentrantLock = rcdVar.b;
        reentrantLock.lock();
        try {
            if (rcdVar.x && !ru2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                rcdVar.f();
                rcdVar.b();
            } else {
                rcdVar.g(ru2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
