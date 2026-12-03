package defpackage;

import android.os.Bundle;
public final class j07 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public j07(i07 i07Var) {
        Bundle bundle;
        this.a = i07Var.a;
        this.b = i07Var.b;
        this.c = i07Var.c;
        this.d = i07Var.d;
        Bundle bundle2 = i07Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
