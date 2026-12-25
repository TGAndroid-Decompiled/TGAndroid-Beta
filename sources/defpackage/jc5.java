package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class jc5 implements bc5 {
    public final uv5 a;

    public jc5(uv5 uv5Var) {
        this.a = uv5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        pq6 pq6Var = (pq6) this.a;
        pq6Var.P = true;
        try {
            ((z63) a.i()).checkLocationSettings(pq6Var.R, new iq6(pq6Var, (byte) 1));
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
