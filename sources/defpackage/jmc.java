package defpackage;

import android.graphics.Point;
import android.view.View;
public final class jmc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final op9 c;

    public jmc(op9 op9Var, View view) {
        this.c = op9Var;
        zxa zxaVar = new zxa((Object) view, (co4) zxa.p, 0.0f);
        op9Var.c = zxaVar;
        zxaVar.m.a(1.0f);
        ((zxa) op9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = am.q;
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
            op9 op9Var = this.c;
            ((zxa) op9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((zxa) op9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((zxa) op9Var.c).h();
            return;
        }
        this.b = false;
    }
}
