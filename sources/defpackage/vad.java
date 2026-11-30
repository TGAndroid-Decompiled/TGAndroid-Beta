package defpackage;

import android.os.Bundle;
public final class vad implements h15, i15 {
    public final yn a;
    public final boolean b;
    public f9d c;

    public vad(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(ft2 ft2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        f9d f9dVar = this.c;
        f9dVar.a.lock();
        try {
            f9dVar.m.x1(ft2Var, ynVar, z);
        } finally {
            f9dVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
