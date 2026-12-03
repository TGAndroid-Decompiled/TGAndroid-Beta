package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class b45 implements t35 {
    public final hn5 a;

    public b45(hn5 hn5Var) {
        this.a = hn5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ih6 ih6Var = (ih6) this.a;
        ih6Var.M = true;
        try {
            ((no3) a.i()).checkLocationSettings(ih6Var.O, new bh6(ih6Var, (byte) 1));
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
