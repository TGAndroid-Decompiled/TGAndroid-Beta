package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class f85 implements x75 {
    public final cq5 a;

    public f85(cq5 cq5Var) {
        this.a = cq5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        zk6 zk6Var = (zk6) this.a;
        zk6Var.P = true;
        try {
            ((cl2) a.i()).checkLocationSettings(zk6Var.R, new sk6(zk6Var, (byte) 1));
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
