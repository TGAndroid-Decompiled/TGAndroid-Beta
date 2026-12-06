package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class r45 implements j45 {
    public final wn5 a;

    public r45(wn5 wn5Var) {
        this.a = wn5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        zh6 zh6Var = (zh6) this.a;
        zh6Var.M = true;
        try {
            ((uo3) a.i()).checkLocationSettings(zh6Var.O, new sh6(zh6Var, (byte) 1));
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
