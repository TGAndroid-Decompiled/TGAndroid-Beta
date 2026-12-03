package defpackage;

import android.os.Bundle;
public final class ped implements t35, u35 {
    public final mo a;
    public final boolean b;
    public zcd c;

    public ped(mo moVar, boolean z) {
        this.a = moVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        mo moVar = this.a;
        boolean z = this.b;
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        zcd zcdVar = this.c;
        zcdVar.a.lock();
        try {
            zcdVar.m.x1(ru2Var, moVar, z);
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
