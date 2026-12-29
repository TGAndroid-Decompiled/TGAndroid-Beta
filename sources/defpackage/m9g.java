package defpackage;

import android.os.Bundle;
public final class m9g implements x75, y75 {
    public final mp a;
    public final boolean b;
    public v7g c;

    public m9g(mp mpVar, boolean z) {
        this.a = mpVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ryh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        mp mpVar = this.a;
        boolean z = this.b;
        ryh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        v7g v7gVar = this.c;
        v7gVar.a.lock();
        try {
            v7gVar.m.p0(wu2Var, mpVar, z);
        } finally {
            v7gVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        ryh.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
