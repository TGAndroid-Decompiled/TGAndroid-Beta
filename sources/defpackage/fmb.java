package defpackage;

import android.content.Context;
public final class fmb extends dp5 {
    public final nmb a;

    public fmb(nmb nmbVar, Context context) {
        super(context);
        this.a = nmbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
