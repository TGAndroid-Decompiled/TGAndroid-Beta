package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class d45 implements v35 {
    public final jn5 a;

    public d45(jn5 jn5Var) {
        this.a = jn5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        kh6 kh6Var = (kh6) this.a;
        kh6Var.M = true;
        try {
            ((oo3) a.i()).checkLocationSettings(kh6Var.O, new dh6(kh6Var, (byte) 1));
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
