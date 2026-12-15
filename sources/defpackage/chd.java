package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class chd implements i65, j65 {
    public final dhd a;

    public chd(dhd dhdVar) {
        this.a = dhdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        dhd dhdVar = this.a;
        n7f.h(dhdVar.I);
        lua luaVar = dhdVar.w;
        n7f.h(luaVar);
        luaVar.B(new bhd(dhdVar));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        boolean z;
        dhd dhdVar = this.a;
        ReentrantLock reentrantLock = dhdVar.b;
        reentrantLock.lock();
        try {
            if (dhdVar.x && !mv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                dhdVar.e();
                dhdVar.b();
            } else {
                dhdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
