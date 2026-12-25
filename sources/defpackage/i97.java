package defpackage;

import android.os.Bundle;
public final class i97 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public i97(h97 h97Var) {
        Bundle bundle;
        this.a = h97Var.a;
        this.b = h97Var.b;
        this.c = h97Var.c;
        this.d = h97Var.d;
        Bundle bundle2 = h97Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
