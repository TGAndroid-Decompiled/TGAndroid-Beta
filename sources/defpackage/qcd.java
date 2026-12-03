package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class qcd implements v35, w35 {
    public final rcd a;

    public qcd(rcd rcdVar) {
        this.a = rcdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        rcd rcdVar = this.a;
        u2f.h(rcdVar.I);
        oqa oqaVar = rcdVar.w;
        u2f.h(oqaVar);
        oqaVar.B(new pcd(rcdVar));
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        boolean z;
        rcd rcdVar = this.a;
        ReentrantLock reentrantLock = rcdVar.b;
        reentrantLock.lock();
        try {
            if (rcdVar.x && !su2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                rcdVar.f();
                rcdVar.b();
            } else {
                rcdVar.g(su2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
