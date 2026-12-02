package defpackage;

import android.os.Bundle;
public final class k07 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public k07(j07 j07Var) {
        Bundle bundle;
        this.a = j07Var.a;
        this.b = j07Var.b;
        this.c = j07Var.c;
        this.d = j07Var.d;
        Bundle bundle2 = j07Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
