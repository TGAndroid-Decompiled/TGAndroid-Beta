package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class q65 implements i65 {
    public final zp5 a;

    public q65(zp5 zp5Var) {
        this.a = zp5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ek6 ek6Var = (ek6) this.a;
        ek6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(ek6Var.O, new xj6(ek6Var, (byte) 1));
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
