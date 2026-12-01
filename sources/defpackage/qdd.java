package defpackage;

import android.os.Bundle;
public final class qdd implements a35, b35 {
    public final yn a;
    public final boolean b;
    public acd c;

    public qdd(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        acd acdVar = this.c;
        acdVar.a.lock();
        try {
            acdVar.m.A1(zt2Var, ynVar, z);
        } finally {
            acdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
