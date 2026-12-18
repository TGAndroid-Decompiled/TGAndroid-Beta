package defpackage;

import android.os.Bundle;
public final class ptd implements wa5, xa5 {
    public final bp a;
    public final boolean b;
    public yrd c;

    public ptd(bp bpVar, boolean z) {
        this.a = bpVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(sw2 sw2Var) {
        bp bpVar = this.a;
        boolean z = this.b;
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        yrd yrdVar = this.c;
        yrdVar.a.lock();
        try {
            yrdVar.m.B(sw2Var, bpVar, z);
        } finally {
            yrdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
