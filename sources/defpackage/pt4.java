package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class pt4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final cu4 c;

    public pt4(cu4 cu4Var) {
        this.c = cu4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        cu4 cu4Var = this.c;
        au4 au4Var = cu4Var.b;
        if (au4Var.e() && !rect.equals(rect2)) {
            cu4Var.h = true;
            if (au4Var.e()) {
                cu4Var.c();
            }
        }
    }
}
