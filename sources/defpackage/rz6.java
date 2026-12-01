package defpackage;

import android.os.Bundle;
public final class rz6 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public rz6(qz6 qz6Var) {
        Bundle bundle;
        this.a = qz6Var.a;
        this.b = qz6Var.b;
        this.c = qz6Var.c;
        this.d = qz6Var.d;
        Bundle bundle2 = qz6Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
