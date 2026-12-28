package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class e85 implements w75 {
    public final aq5 a;

    public e85(aq5 aq5Var) {
        this.a = aq5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ek6 ek6Var = (ek6) this.a;
        ek6Var.P = true;
        try {
            ((bl2) a.i()).checkLocationSettings(ek6Var.R, new xj6(ek6Var, (byte) 1));
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
