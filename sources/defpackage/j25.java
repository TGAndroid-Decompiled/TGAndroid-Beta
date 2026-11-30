package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class j25 implements b25 {
    public final ql5 a;

    public j25(ql5 ql5Var) {
        this.a = ql5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        rf6 rf6Var = (rf6) this.a;
        rf6Var.M = true;
        try {
            ((cn3) a.i()).checkLocationSettings(rf6Var.O, new kf6(rf6Var, (byte) 1));
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
