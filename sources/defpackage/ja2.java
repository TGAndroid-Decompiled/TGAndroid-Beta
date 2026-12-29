package defpackage;

import android.content.Context;
public final class ja2 extends k73 {
    public final ma2 m2;

    public ja2(ma2 ma2Var, Context context, ule uleVar, int i) {
        super(i, uleVar, context);
        this.m2 = ma2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, nm.M(30.0f), null);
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
        return this.m2.o0();
    }
}
