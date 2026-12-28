package defpackage;

import android.content.Context;
public final class ia2 extends j73 {
    public final la2 m2;

    public ia2(la2 la2Var, Context context, wie wieVar, int i) {
        super(i, wieVar, context);
        this.m2 = la2Var;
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
