package defpackage;

import android.content.Context;
public final class sc2 extends oa3 {
    public final vc2 m2;

    public sc2(vc2 vc2Var, Context context, h8c h8cVar, int i) {
        super(i, h8cVar, context);
        this.m2 = vc2Var;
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
