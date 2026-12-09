package defpackage;

import android.content.Context;
public final class n16 extends hf9 {
    public final r16 g3;

    public n16(r16 r16Var, Context context) {
        super(context, null);
        this.g3 = r16Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
