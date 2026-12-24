package defpackage;

import android.os.Bundle;
public final class cwd implements ec5, fc5 {
    public final bq a;
    public final boolean b;
    public lud c;

    public cwd(bq bqVar, boolean z) {
        this.a = bqVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(vx2 vx2Var) {
        bq bqVar = this.a;
        boolean z = this.b;
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        lud ludVar = this.c;
        ludVar.a.lock();
        try {
            ludVar.m.V(vx2Var, bqVar, z);
        } finally {
            ludVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
