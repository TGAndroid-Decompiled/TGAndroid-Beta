package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class ahd implements g65, h65 {
    public final bhd a;

    public ahd(bhd bhdVar) {
        this.a = bhdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        bhd bhdVar = this.a;
        l7f.h(bhdVar.I);
        jua juaVar = bhdVar.w;
        l7f.h(juaVar);
        juaVar.B(new zgd(bhdVar));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        boolean z;
        bhd bhdVar = this.a;
        ReentrantLock reentrantLock = bhdVar.b;
        reentrantLock.lock();
        try {
            if (bhdVar.x && !mv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bhdVar.e();
                bhdVar.b();
            } else {
                bhdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
