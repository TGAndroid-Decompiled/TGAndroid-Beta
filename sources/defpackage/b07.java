package defpackage;

import android.os.Bundle;
public final class b07 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public b07(a07 a07Var) {
        Bundle bundle;
        this.a = a07Var.a;
        this.b = a07Var.b;
        this.c = a07Var.c;
        this.d = a07Var.d;
        Bundle bundle2 = a07Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
