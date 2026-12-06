package defpackage;

import android.view.View;
public final class moa implements View.OnLayoutChangeListener {
    public final oqa a;

    public moa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        t7 t7Var = this.a.q0;
        if (t7Var == null) {
            return;
        }
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }
}
