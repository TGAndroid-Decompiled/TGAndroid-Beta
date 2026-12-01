package defpackage;

import android.os.Bundle;
public final class qz6 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public qz6(pz6 pz6Var) {
        Bundle bundle;
        this.a = pz6Var.a;
        this.b = pz6Var.b;
        this.c = pz6Var.c;
        this.d = pz6Var.d;
        Bundle bundle2 = pz6Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
