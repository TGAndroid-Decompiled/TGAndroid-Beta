package defpackage;

import android.os.Bundle;
public final class t27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public t27(s27 s27Var) {
        Bundle bundle;
        this.a = s27Var.a;
        this.b = s27Var.b;
        this.c = s27Var.c;
        this.d = s27Var.d;
        Bundle bundle2 = s27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
