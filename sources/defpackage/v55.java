package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class v55 implements n55 {
    public final ap5 a;

    public v55(ap5 ap5Var) {
        this.a = ap5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ej6 ej6Var = (ej6) this.a;
        ej6Var.M = true;
        try {
            ((xo3) a.i()).checkLocationSettings(ej6Var.O, new xi6(ej6Var, (byte) 1));
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
