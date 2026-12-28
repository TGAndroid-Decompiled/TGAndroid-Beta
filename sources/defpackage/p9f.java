package defpackage;

import android.graphics.Point;
import android.view.View;
public final class p9f implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final wa7 c;

    public p9f(wa7 wa7Var, View view) {
        this.c = wa7Var;
        xxa xxaVar = new xxa((Object) view, (mp4) xxa.p, 0.0f);
        wa7Var.c = xxaVar;
        xxaVar.m.a(1.0f);
        ((xxa) wa7Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = nm.q;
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
            wa7 wa7Var = this.c;
            ((xxa) wa7Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((xxa) wa7Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((xxa) wa7Var.c).h();
            return;
        }
        this.b = false;
    }
}
