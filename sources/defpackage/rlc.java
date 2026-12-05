package defpackage;

import android.graphics.Point;
import android.view.View;
public final class rlc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final du9 c;

    public rlc(du9 du9Var, View view) {
        this.c = du9Var;
        axa axaVar = new axa((Object) view, (xn4) axa.p, 0.0f);
        du9Var.c = axaVar;
        axaVar.m.a(1.0f);
        ((axa) du9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = pl.q;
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
            du9 du9Var = this.c;
            ((axa) du9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((axa) du9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((axa) du9Var.c).h();
            return;
        }
        this.b = false;
    }
}
