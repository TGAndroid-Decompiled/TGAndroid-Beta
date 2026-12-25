package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class tsd implements bc5, cc5 {
    public final usd a;

    public tsd(usd usdVar) {
        this.a = usdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        usd usdVar = this.a;
        rjf.h(usdVar.L);
        t2b t2bVar = usdVar.w;
        rjf.h(t2bVar);
        t2bVar.B(new ssd(usdVar));
    }

    @Override
    public final void onConnectionFailed(tx2 tx2Var) {
        boolean z;
        usd usdVar = this.a;
        ReentrantLock reentrantLock = usdVar.b;
        reentrantLock.lock();
        try {
            if (usdVar.x && !tx2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                usdVar.g();
                usdVar.a();
            } else {
                usdVar.h(tx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
