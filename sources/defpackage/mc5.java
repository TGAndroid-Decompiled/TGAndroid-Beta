package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class mc5 implements ec5 {
    public final yv5 a;

    public mc5(yv5 yv5Var) {
        this.a = yv5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        sq6 sq6Var = (sq6) this.a;
        sq6Var.P = true;
        try {
            ((b73) a.i()).checkLocationSettings(sq6Var.R, new lq6(sq6Var, (byte) 1));
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
