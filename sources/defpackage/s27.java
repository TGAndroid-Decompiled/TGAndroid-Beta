package defpackage;

import android.os.Bundle;
public final class s27 {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Bundle e;

    public s27(r27 r27Var) {
        Bundle bundle;
        this.a = r27Var.a;
        this.b = r27Var.b;
        this.c = r27Var.c;
        this.d = r27Var.d;
        Bundle bundle2 = r27Var.e;
        if (bundle2 == null) {
            bundle = Bundle.EMPTY;
        } else {
            bundle = new Bundle(bundle2);
        }
        this.e = bundle;
    }
}
