package defpackage;

import android.content.Context;
public final class oa2 extends h83 {
    public final ra2 j2;

    public oa2(ra2 ra2Var, Context context, yxb yxbVar, int i) {
        super(i, yxbVar, context);
        this.j2 = ra2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.B0(0, bm.M(30.0f), null);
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
