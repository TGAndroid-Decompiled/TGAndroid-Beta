package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class i35 implements a35 {
    public final om5 a;

    public i35(om5 om5Var) {
        this.a = om5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        pg6 pg6Var = (pg6) this.a;
        pg6Var.M = true;
        try {
            ((vn3) a.i()).checkLocationSettings(pg6Var.O, new ig6(pg6Var, (byte) 1));
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
