package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class l45 implements d45 {
    public final qn5 a;

    public l45(qn5 qn5Var) {
        this.a = qn5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        uh6 uh6Var = (uh6) this.a;
        uh6Var.M = true;
        try {
            ((oo3) a.i()).checkLocationSettings(uh6Var.O, new nh6(uh6Var, (byte) 1));
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
