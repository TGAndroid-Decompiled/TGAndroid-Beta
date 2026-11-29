package defpackage;

import android.os.Bundle;
public final class ky6 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public ky6(jy6 jy6Var) {
        Bundle bundle;
        this.a = jy6Var.a;
        this.b = jy6Var.b;
        this.c = jy6Var.c;
        this.d = jy6Var.d;
        Bundle bundle2 = jy6Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
