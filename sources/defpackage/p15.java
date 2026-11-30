package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class p15 implements h15 {
    public final mk5 a;

    public p15(mk5 mk5Var) {
        this.a = mk5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        me6 me6Var = (me6) this.a;
        me6Var.M = true;
        try {
            ((zm3) a.i()).checkLocationSettings(me6Var.O, new fe6(me6Var, (byte) 1));
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
