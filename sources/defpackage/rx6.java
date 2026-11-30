package defpackage;

import android.os.Bundle;
public final class rx6 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public rx6(qx6 qx6Var) {
        Bundle bundle;
        this.a = qx6Var.a;
        this.b = qx6Var.b;
        this.c = qx6Var.c;
        this.d = qx6Var.d;
        Bundle bundle2 = qx6Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
