package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class k55 implements c55 {
    public final wm5 a;

    public k55(wm5 wm5Var) {
        this.a = wm5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ih6 ih6Var = (ih6) this.a;
        ih6Var.P = true;
        try {
            ((oh2) a.i()).checkLocationSettings(ih6Var.R, new zg6(ih6Var, (byte) 0));
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
