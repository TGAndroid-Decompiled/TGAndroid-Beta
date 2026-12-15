package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class n65 implements f65 {
    public final wp5 a;

    public n65(wp5 wp5Var) {
        this.a = wp5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        bk6 bk6Var = (bk6) this.a;
        bk6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(bk6Var.O, new uj6(bk6Var, (byte) 1));
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
