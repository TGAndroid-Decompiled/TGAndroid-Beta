package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class cfg implements c55, d55 {
    public final dfg a;

    public cfg(dfg dfgVar) {
        this.a = dfgVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        dfg dfgVar = this.a;
        z6i.h(dfgVar.L);
        pna pnaVar = dfgVar.w;
        z6i.h(pnaVar);
        pnaVar.B(new bfg(dfgVar));
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        boolean z;
        dfg dfgVar = this.a;
        ReentrantLock reentrantLock = dfgVar.b;
        reentrantLock.lock();
        try {
            if (dfgVar.x && !gt2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                dfgVar.f();
                dfgVar.a();
            } else {
                dfgVar.g(gt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
