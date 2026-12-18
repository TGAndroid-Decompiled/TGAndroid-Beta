package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class eb5 implements wa5 {
    public final ru5 a;

    public eb5(ru5 ru5Var) {
        this.a = ru5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        jp6 jp6Var = (jp6) this.a;
        jp6Var.P = true;
        try {
            ((re3) a.i()).checkLocationSettings(jp6Var.R, new cp6(jp6Var, (byte) 1));
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
