package defpackage;

import android.os.Bundle;
public final class sy6 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public sy6(ry6 ry6Var) {
        Bundle bundle;
        this.a = ry6Var.a;
        this.b = ry6Var.b;
        this.c = ry6Var.c;
        this.d = ry6Var.d;
        Bundle bundle2 = ry6Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
