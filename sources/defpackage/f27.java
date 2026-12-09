package defpackage;

import android.os.Bundle;
public final class f27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public f27(e27 e27Var) {
        Bundle bundle;
        this.a = e27Var.a;
        this.b = e27Var.b;
        this.c = e27Var.c;
        this.d = e27Var.d;
        Bundle bundle2 = e27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
