package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class v55 implements n55 {
    public final zo5 a;

    public v55(zo5 zo5Var) {
        this.a = zo5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        dj6 dj6Var = (dj6) this.a;
        dj6Var.M = true;
        try {
            ((wo3) a.i()).checkLocationSettings(dj6Var.O, new wi6(dj6Var, (byte) 1));
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
