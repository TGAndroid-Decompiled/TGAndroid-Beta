package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class mkd implements q65, r65 {
    public final nkd a;

    public mkd(nkd nkdVar) {
        this.a = nkdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        nkd nkdVar = this.a;
        raf.h(nkdVar.I);
        cwa cwaVar = nkdVar.w;
        raf.h(cwaVar);
        cwaVar.B(new lkd(nkdVar));
    }

    @Override
    public final void onConnectionFailed(kv2 kv2Var) {
        boolean z;
        nkd nkdVar = this.a;
        ReentrantLock reentrantLock = nkdVar.b;
        reentrantLock.lock();
        try {
            if (nkdVar.x && !kv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                nkdVar.g();
                nkdVar.c();
            } else {
                nkdVar.h(kv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
