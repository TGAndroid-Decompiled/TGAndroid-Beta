package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class tp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final gq4 c;

    public tp4(gq4 gq4Var) {
        this.c = gq4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        gq4 gq4Var = this.c;
        eq4 eq4Var = gq4Var.b;
        if (eq4Var.e() && !rect.equals(rect2)) {
            gq4Var.h = true;
            if (eq4Var.e()) {
                gq4Var.c();
            }
        }
    }
}
