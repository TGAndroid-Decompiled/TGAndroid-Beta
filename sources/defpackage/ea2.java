package defpackage;

import android.content.Context;
public final class ea2 extends l73 {
    public final ha2 j2;

    public ea2(ha2 ha2Var, Context context, stb stbVar, int i) {
        super(i, stbVar, context);
        this.j2 = ha2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, ol.M(30.0f), null);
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
