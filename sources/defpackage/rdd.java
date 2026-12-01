package defpackage;

import android.os.Bundle;
public final class rdd implements z25, a35 {
    public final yn a;
    public final boolean b;
    public bcd c;

    public rdd(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        bcd bcdVar = this.c;
        bcdVar.a.lock();
        try {
            bcdVar.m.A1(zt2Var, ynVar, z);
        } finally {
            bcdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
