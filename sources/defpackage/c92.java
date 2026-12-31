package defpackage;

import android.content.Context;
public final class c92 extends u53 {
    public final f92 m2;

    public c92(f92 f92Var, Context context, wue wueVar, int i) {
        super(i, wueVar, context);
        this.m2 = f92Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, pm.M(30.0f), null);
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
