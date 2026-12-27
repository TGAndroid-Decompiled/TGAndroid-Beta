package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class gc5 implements yb5 {
    public final pv5 a;

    public gc5(pv5 pv5Var) {
        this.a = pv5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        lq6 lq6Var = (lq6) this.a;
        lq6Var.P = true;
        try {
            ((t63) a.i()).checkLocationSettings(lq6Var.R, new eq6(lq6Var, (byte) 1));
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
