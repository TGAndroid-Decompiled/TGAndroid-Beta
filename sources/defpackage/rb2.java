package defpackage;

import android.content.Context;
public final class rb2 extends k93 {
    public final ub2 m2;

    public rb2(ub2 ub2Var, Context context, f6c f6cVar, int i) {
        super(i, f6cVar, context);
        this.m2 = ub2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, cm.M(30.0f), null);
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
