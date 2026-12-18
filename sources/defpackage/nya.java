package defpackage;

import android.view.View;
public final class nya implements View.OnLayoutChangeListener {
    public final m0b a;

    public nya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        t7 t7Var = this.a.e0;
        if (t7Var == null) {
            return;
        }
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }
}
