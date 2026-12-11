package defpackage;

import android.os.Bundle;
public final class t17 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public t17(s17 s17Var) {
        Bundle bundle;
        this.a = s17Var.a;
        this.b = s17Var.b;
        this.c = s17Var.c;
        this.d = s17Var.d;
        Bundle bundle2 = s17Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
