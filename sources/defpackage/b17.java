package defpackage;

import android.os.Bundle;
public final class b17 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public b17(a17 a17Var) {
        Bundle bundle;
        this.a = a17Var.a;
        this.b = a17Var.b;
        this.c = a17Var.c;
        this.d = a17Var.d;
        Bundle bundle2 = a17Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
