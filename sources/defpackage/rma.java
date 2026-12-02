package defpackage;

import android.view.View;
public final class rma implements View.OnLayoutChangeListener {
    public final uoa a;

    public rma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        r7 r7Var = this.a.q0;
        if (r7Var == null) {
            return;
        }
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }
}
