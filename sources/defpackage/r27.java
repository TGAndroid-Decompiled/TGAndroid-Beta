package defpackage;

import android.os.Bundle;
public final class r27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public r27(q27 q27Var) {
        Bundle bundle;
        this.a = q27Var.a;
        this.b = q27Var.b;
        this.c = q27Var.c;
        this.d = q27Var.d;
        Bundle bundle2 = q27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
