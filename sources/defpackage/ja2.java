package defpackage;

import android.content.Context;
public final class ja2 extends p73 {
    public final ma2 j2;

    public ja2(ma2 ma2Var, Context context, nvb nvbVar, int i) {
        super(i, nvbVar, context);
        this.j2 = ma2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, ul.M(30.0f), null);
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
        return this.j2.g0();
    }
}
