package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class m7g implements x75, y75 {
    public final n7g a;

    public m7g(n7g n7gVar) {
        this.a = n7gVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        n7g n7gVar = this.a;
        ryh.h(n7gVar.L);
        gua guaVar = n7gVar.w;
        ryh.h(guaVar);
        guaVar.B(new l7g(n7gVar));
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        boolean z;
        n7g n7gVar = this.a;
        ReentrantLock reentrantLock = n7gVar.b;
        reentrantLock.lock();
        try {
            if (n7gVar.x && !wu2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                n7gVar.f();
                n7gVar.a();
            } else {
                n7gVar.g(wu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
