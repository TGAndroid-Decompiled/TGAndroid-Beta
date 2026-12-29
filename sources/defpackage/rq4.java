package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class rq4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final er4 c;

    public rq4(er4 er4Var) {
        this.c = er4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        er4 er4Var = this.c;
        cr4 cr4Var = er4Var.b;
        if (cr4Var.e() && !rect.equals(rect2)) {
            er4Var.h = true;
            if (cr4Var.e()) {
                er4Var.c();
            }
        }
    }
}
