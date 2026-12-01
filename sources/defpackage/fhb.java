package defpackage;

import android.content.Context;
public final class fhb extends vl5 {
    public final nhb a;

    public fhb(nhb nhbVar, Context context) {
        super(context);
        this.a = nhbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        m30 m30Var = this.a.G0;
        if (m30Var != null) {
            m30Var.m();
        }
    }
}
