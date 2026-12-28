package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class qq4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final dr4 c;

    public qq4(dr4 dr4Var) {
        this.c = dr4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        dr4 dr4Var = this.c;
        br4 br4Var = dr4Var.b;
        if (br4Var.e() && !rect.equals(rect2)) {
            dr4Var.h = true;
            if (br4Var.e()) {
                dr4Var.c();
            }
        }
    }
}
