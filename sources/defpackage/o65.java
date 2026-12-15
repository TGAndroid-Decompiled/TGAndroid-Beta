package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class o65 implements g65 {
    public final xp5 a;

    public o65(xp5 xp5Var) {
        this.a = xp5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ck6 ck6Var = (ck6) this.a;
        ck6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(ck6Var.O, new vj6(ck6Var, (byte) 1));
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
