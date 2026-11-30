package defpackage;

import android.graphics.Point;
import android.view.View;
public final class aic implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final er9 c;

    public aic(er9 er9Var, View view) {
        this.c = er9Var;
        pta ptaVar = new pta((Object) view, (wl4) pta.p, 0.0f);
        er9Var.c = ptaVar;
        ptaVar.m.a(1.0f);
        ((pta) er9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = hl.q;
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
            er9 er9Var = this.c;
            ((pta) er9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((pta) er9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((pta) er9Var.c).h();
            return;
        }
        this.b = false;
    }
}
