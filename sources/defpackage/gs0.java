package defpackage;

import android.content.Context;
public final class gs0 extends ks0 {
    public final ls0 s;

    public gs0(ls0 ls0Var, Context context) {
        super(ls0Var, context);
        this.s = ls0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        teb tebVar = this.s.s;
        if (tebVar != null) {
            lhb lhbVar = this.e;
            if (lhbVar != null && lhbVar.C) {
                z = true;
            } else {
                z = false;
            }
            tebVar.e(z, true);
        }
    }
}
