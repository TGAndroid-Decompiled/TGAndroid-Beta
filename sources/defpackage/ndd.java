package defpackage;

import android.os.Bundle;
public final class ndd implements z25, a35 {
    public final yn a;
    public final boolean b;
    public xbd c;

    public ndd(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        t1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        t1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        xbd xbdVar = this.c;
        xbdVar.a.lock();
        try {
            xbdVar.m.A1(zt2Var, ynVar, z);
        } finally {
            xbdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        t1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
