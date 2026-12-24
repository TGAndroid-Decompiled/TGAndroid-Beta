package defpackage;

import android.os.Bundle;
public final class lmd implements q65, r65 {
    public final ap a;
    public final boolean b;
    public vkd c;

    public lmd(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        saf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(kv2 kv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        saf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        vkd vkdVar = this.c;
        vkdVar.a.lock();
        try {
            vkdVar.m.q(kv2Var, apVar, z);
        } finally {
            vkdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        saf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
