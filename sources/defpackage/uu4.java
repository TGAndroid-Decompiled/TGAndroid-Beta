package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class uu4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final hv4 c;

    public uu4(hv4 hv4Var) {
        this.c = hv4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        hv4 hv4Var = this.c;
        fv4 fv4Var = hv4Var.b;
        if (fv4Var.e() && !rect.equals(rect2)) {
            hv4Var.h = true;
            if (fv4Var.e()) {
                hv4Var.c();
            }
        }
    }
}
