package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class h35 implements z25 {
    public final nm5 a;

    public h35(nm5 nm5Var) {
        this.a = nm5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        og6 og6Var = (og6) this.a;
        og6Var.M = true;
        try {
            ((un3) a.i()).checkLocationSettings(og6Var.O, new hg6(og6Var, (byte) 1));
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
