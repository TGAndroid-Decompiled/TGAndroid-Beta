package defpackage;

import android.content.Context;
public final class r92 extends s63 {
    public final u92 j2;

    public r92(u92 u92Var, Context context, ysb ysbVar, int i) {
        super(i, ysbVar, context);
        this.j2 = u92Var;
    }

    @Override
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, gl.M(30.0f), null);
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
        return this.j2.f0();
    }
}
