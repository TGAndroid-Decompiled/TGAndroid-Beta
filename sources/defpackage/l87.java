package defpackage;

import android.os.Bundle;
public final class l87 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public l87(k87 k87Var) {
        Bundle bundle;
        this.a = k87Var.a;
        this.b = k87Var.b;
        this.c = k87Var.c;
        this.d = k87Var.d;
        Bundle bundle2 = k87Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
