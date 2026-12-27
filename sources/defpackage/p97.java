package defpackage;

import android.os.Bundle;
public final class p97 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public p97(o97 o97Var) {
        Bundle bundle;
        this.a = o97Var.a;
        this.b = o97Var.b;
        this.c = o97Var.c;
        this.d = o97Var.d;
        Bundle bundle2 = o97Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
