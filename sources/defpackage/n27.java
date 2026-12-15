package defpackage;

import android.os.Bundle;
public final class n27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public n27(m27 m27Var) {
        Bundle bundle;
        this.a = m27Var.a;
        this.b = m27Var.b;
        this.c = m27Var.c;
        this.d = m27Var.d;
        Bundle bundle2 = m27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
