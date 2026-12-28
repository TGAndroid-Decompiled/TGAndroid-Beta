package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class s3g implements w75, x75 {
    public final t3g a;

    public s3g(t3g t3gVar) {
        this.a = t3gVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        t3g t3gVar = this.a;
        dvh.h(t3gVar.L);
        nsa nsaVar = t3gVar.w;
        dvh.h(nsaVar);
        nsaVar.B(new r3g(t3gVar));
    }

    @Override
    public final void onConnectionFailed(vu2 vu2Var) {
        boolean z;
        t3g t3gVar = this.a;
        ReentrantLock reentrantLock = t3gVar.b;
        reentrantLock.lock();
        try {
            if (t3gVar.x && !vu2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                t3gVar.f();
                t3gVar.a();
            } else {
                t3gVar.g(vu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
