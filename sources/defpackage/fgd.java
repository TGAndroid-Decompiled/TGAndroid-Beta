package defpackage;

import android.os.Bundle;
public final class fgd implements d45, e45 {
    public final no a;
    public final boolean b;
    public oed c;

    public fgd(no noVar, boolean z) {
        this.a = noVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        no noVar = this.a;
        boolean z = this.b;
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        oed oedVar = this.c;
        oedVar.a.lock();
        try {
            oedVar.m.y1(su2Var, noVar, z);
        } finally {
            oedVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
