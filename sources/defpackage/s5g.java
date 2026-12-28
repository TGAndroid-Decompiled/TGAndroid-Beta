package defpackage;

import android.os.Bundle;
public final class s5g implements w75, x75 {
    public final mp a;
    public final boolean b;
    public b4g c;

    public s5g(mp mpVar, boolean z) {
        this.a = mpVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        dvh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(vu2 vu2Var) {
        mp mpVar = this.a;
        boolean z = this.b;
        dvh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        b4g b4gVar = this.c;
        b4gVar.a.lock();
        try {
            b4gVar.m.p0(vu2Var, mpVar, z);
        } finally {
            b4gVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        dvh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
