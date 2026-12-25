package defpackage;

import android.content.Context;
public final class qc2 extends ma3 {
    public final tc2 m2;

    public qc2(tc2 tc2Var, Context context, z6c z6cVar, int i) {
        super(i, z6cVar, context);
        this.m2 = tc2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, cn.M(30.0f), null);
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        if (i != 2131296496 && i != 16908320) {
            if (i != 16908322 && i != 16908321) {
                return super.onTextContextMenuItem(i);
            }
            return false;
        }
        return this.m2.n0();
    }
}
