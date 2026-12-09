package defpackage;

import android.content.Context;
public final class na2 extends v73 {
    public final qa2 j2;

    public na2(qa2 qa2Var, Context context, iwb iwbVar, int i) {
        super(i, iwbVar, context);
        this.j2 = qa2Var;
    }

    @Override
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, bm.M(30.0f), null);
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
