package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class oad implements b25, c25 {
    public final pad a;

    public oad(pad padVar) {
        this.a = padVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        pad padVar = this.a;
        r0f.h(padVar.I);
        qoa qoaVar = padVar.w;
        r0f.h(qoaVar);
        qoaVar.B(new nad(padVar));
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        boolean z;
        pad padVar = this.a;
        ReentrantLock reentrantLock = padVar.b;
        reentrantLock.lock();
        try {
            if (padVar.x && !gt2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                padVar.f();
                padVar.b();
            } else {
                padVar.g(gt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
