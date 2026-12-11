package defpackage;

import android.content.Context;
public final class l16 extends ye9 {
    public final p16 g3;

    public l16(p16 p16Var, Context context) {
        super(context, null);
        this.g3 = p16Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
