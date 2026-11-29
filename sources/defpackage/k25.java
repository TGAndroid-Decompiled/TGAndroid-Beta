package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class k25 implements c25 {
    public final hl5 a;

    public k25(hl5 hl5Var) {
        this.a = hl5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        hf6 hf6Var = (hf6) this.a;
        hf6Var.M = true;
        try {
            ((wn3) a.i()).checkLocationSettings(hf6Var.O, new af6(hf6Var, (byte) 1));
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
