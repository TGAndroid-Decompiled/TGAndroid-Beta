package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class l65 implements d65 {
    public final up5 a;

    public l65(up5 up5Var) {
        this.a = up5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        zj6 zj6Var = (zj6) this.a;
        zj6Var.M = true;
        try {
            ((jp3) a.i()).checkLocationSettings(zj6Var.O, new sj6(zj6Var, (byte) 1));
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
