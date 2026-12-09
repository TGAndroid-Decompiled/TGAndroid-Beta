package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class efd implements n55, o55 {
    public final ffd a;

    public efd(ffd ffdVar) {
        this.a = ffdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ffd ffdVar = this.a;
        o5f.h(ffdVar.I);
        dta dtaVar = ffdVar.w;
        o5f.h(dtaVar);
        dtaVar.B(new dfd(ffdVar));
    }

    @Override
    public final void onConnectionFailed(bv2 bv2Var) {
        boolean z;
        ffd ffdVar = this.a;
        ReentrantLock reentrantLock = ffdVar.b;
        reentrantLock.lock();
        try {
            if (ffdVar.x && !bv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ffdVar.f();
                ffdVar.b();
            } else {
                ffdVar.g(bv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
