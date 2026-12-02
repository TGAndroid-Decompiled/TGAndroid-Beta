package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class c45 implements u35 {
    public final in5 a;

    public c45(in5 in5Var) {
        this.a = in5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        jh6 jh6Var = (jh6) this.a;
        jh6Var.M = true;
        try {
            ((no3) a.i()).checkLocationSettings(jh6Var.O, new ch6(jh6Var, (byte) 1));
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
