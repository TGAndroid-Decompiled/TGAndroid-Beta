package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class idf implements yb5, zb5 {
    public final jdf a;

    public idf(jdf jdfVar) {
        this.a = jdfVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        jdf jdfVar = this.a;
        g4h.h(jdfVar.L);
        l3b l3bVar = jdfVar.w;
        g4h.h(l3bVar);
        l3bVar.B(new hdf(jdfVar));
    }

    @Override
    public final void onConnectionFailed(nx2 nx2Var) {
        boolean z;
        jdf jdfVar = this.a;
        ReentrantLock reentrantLock = jdfVar.b;
        reentrantLock.lock();
        try {
            if (jdfVar.x && !nx2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jdfVar.g();
                jdfVar.c();
            } else {
                jdfVar.h(nx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
