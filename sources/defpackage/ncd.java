package defpackage;

import android.os.Bundle;
public final class ncd implements b25, c25 {
    public final zn a;
    public final boolean b;
    public xad c;

    public ncd(zn znVar, boolean z) {
        this.a = znVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        r0f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        zn znVar = this.a;
        boolean z = this.b;
        r0f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        xad xadVar = this.c;
        xadVar.a.lock();
        try {
            xadVar.m.x1(gt2Var, znVar, z);
        } finally {
            xadVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        r0f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
