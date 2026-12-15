package defpackage;

import android.os.Bundle;
public final class pid implements d65, e65 {
    public final ap a;
    public final boolean b;
    public ygd c;

    public pid(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        z6f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        z6f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        ygd ygdVar = this.c;
        ygdVar.a.lock();
        try {
            ygdVar.m.h1(mv2Var, apVar, z);
        } finally {
            ygdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        z6f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
