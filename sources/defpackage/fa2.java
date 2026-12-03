package defpackage;

import android.content.Context;
public final class fa2 extends m73 {
    public final ia2 j2;

    public fa2(ia2 ia2Var, Context context, stb stbVar, int i) {
        super(i, stbVar, context);
        this.j2 = ia2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, pl.M(30.0f), null);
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
