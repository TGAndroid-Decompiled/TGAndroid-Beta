package defpackage;

import android.content.Context;
public final class kc2 extends fa3 {
    public final nc2 m2;

    public kc2(nc2 nc2Var, Context context, krd krdVar, int i) {
        super(i, krdVar, context);
        this.m2 = nc2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, an.M(30.0f), null);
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
