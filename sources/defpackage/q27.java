package defpackage;

import android.os.Bundle;
public final class q27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public q27(p27 p27Var) {
        Bundle bundle;
        this.a = p27Var.a;
        this.b = p27Var.b;
        this.c = p27Var.c;
        this.d = p27Var.d;
        Bundle bundle2 = p27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
