package defpackage;

import android.os.Bundle;
public final class hbd implements c25, d25 {
    public final ap a;
    public final boolean b;
    public r9d c;

    public hbd(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        hze.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(cu2 cu2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        hze.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        r9d r9dVar = this.c;
        r9dVar.a.lock();
        try {
            r9dVar.m.x1(cu2Var, apVar, z);
        } finally {
            r9dVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        hze.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
