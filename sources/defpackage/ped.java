package defpackage;

import android.os.Bundle;
public final class ped implements v35, w35 {
    public final no a;
    public final boolean b;
    public zcd c;

    public ped(no noVar, boolean z) {
        this.a = noVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        no noVar = this.a;
        boolean z = this.b;
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        zcd zcdVar = this.c;
        zcdVar.a.lock();
        try {
            zcdVar.m.x1(su2Var, noVar, z);
        } finally {
            zcdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
