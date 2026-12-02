package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class rcd implements u35, v35 {
    public final scd a;

    public rcd(scd scdVar) {
        this.a = scdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        scd scdVar = this.a;
        v2f.h(scdVar.I);
        oqa oqaVar = scdVar.w;
        v2f.h(oqaVar);
        oqaVar.B(new qcd(scdVar));
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        boolean z;
        scd scdVar = this.a;
        ReentrantLock reentrantLock = scdVar.b;
        reentrantLock.lock();
        try {
            if (scdVar.x && !ru2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                scdVar.f();
                scdVar.b();
            } else {
                scdVar.g(ru2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
