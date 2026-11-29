package defpackage;

import android.content.Context;
public final class t92 extends t63 {
    public final w92 j2;

    public t92(w92 w92Var, Context context, wqb wqbVar, int i) {
        super(i, wqbVar, context);
        this.j2 = w92Var;
    }

    @Override
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.y0(0, hm.L(30.0f), null);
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
