package defpackage;

import android.graphics.Point;
import android.view.View;
public final class cjc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final ds9 c;

    public cjc(ds9 ds9Var, View view) {
        this.c = ds9Var;
        qua quaVar = new qua((Object) view, (tm4) qua.p, 0.0f);
        ds9Var.c = quaVar;
        quaVar.m.a(1.0f);
        ((qua) ds9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = gl.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 != 0 && i6 != i2 && !this.b) {
            ds9 ds9Var = this.c;
            ((qua) ds9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((qua) ds9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((qua) ds9Var.c).h();
            return;
        }
        this.b = false;
    }
}
