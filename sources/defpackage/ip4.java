package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class ip4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final vp4 c;

    public ip4(vp4 vp4Var) {
        this.c = vp4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        vp4 vp4Var = this.c;
        tp4 tp4Var = vp4Var.b;
        if (tp4Var.e() && !rect.equals(rect2)) {
            vp4Var.h = true;
            if (tp4Var.e()) {
                vp4Var.c();
            }
        }
    }
}
