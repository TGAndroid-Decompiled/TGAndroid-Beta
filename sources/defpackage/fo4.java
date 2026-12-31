package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class fo4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final so4 c;

    public fo4(so4 so4Var) {
        this.c = so4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        so4 so4Var = this.c;
        qo4 qo4Var = so4Var.b;
        if (qo4Var.e() && !rect.equals(rect2)) {
            so4Var.h = true;
            if (qo4Var.e()) {
                so4Var.c();
            }
        }
    }
}
