package defpackage;

import android.content.Context;
public final class la2 extends t73 {
    public final oa2 j2;

    public la2(oa2 oa2Var, Context context, ewb ewbVar, int i) {
        super(i, ewbVar, context);
        this.j2 = oa2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, am.M(30.0f), null);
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
        return this.j2.h0();
    }
}
