package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class led implements j45, k45 {
    public final med a;

    public led(med medVar) {
        this.a = medVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        med medVar = this.a;
        r4f.h(medVar.I);
        hsa hsaVar = medVar.w;
        r4f.h(hsaVar);
        hsaVar.B(new ked(medVar));
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        boolean z;
        med medVar = this.a;
        ReentrantLock reentrantLock = medVar.b;
        reentrantLock.lock();
        try {
            if (medVar.x && !wu2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                medVar.f();
                medVar.b();
            } else {
                medVar.g(wu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
