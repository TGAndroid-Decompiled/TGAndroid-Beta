package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class fed implements d45, e45 {
    public final ged a;

    public fed(ged gedVar) {
        this.a = gedVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ged gedVar = this.a;
        n4f.h(gedVar.I);
        ura uraVar = gedVar.w;
        n4f.h(uraVar);
        uraVar.B(new eed(gedVar));
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        boolean z;
        ged gedVar = this.a;
        ReentrantLock reentrantLock = gedVar.b;
        reentrantLock.lock();
        try {
            if (gedVar.x && !su2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                gedVar.f();
                gedVar.b();
            } else {
                gedVar.g(su2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
