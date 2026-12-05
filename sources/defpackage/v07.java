package defpackage;

import android.os.Bundle;
public final class v07 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public v07(u07 u07Var) {
        Bundle bundle;
        this.a = u07Var.a;
        this.b = u07Var.b;
        this.c = u07Var.c;
        this.d = u07Var.d;
        Bundle bundle2 = u07Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
