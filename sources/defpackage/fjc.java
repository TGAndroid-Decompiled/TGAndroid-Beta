package defpackage;

import android.graphics.Point;
import android.view.View;
public final class fjc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final gs9 c;

    public fjc(gs9 gs9Var, View view) {
        this.c = gs9Var;
        tua tuaVar = new tua((Object) view, (um4) tua.p, 0.0f);
        gs9Var.c = tuaVar;
        tuaVar.m.a(1.0f);
        ((tua) gs9Var.c).m.b(350.0f);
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
            gs9 gs9Var = this.c;
            ((tua) gs9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((tua) gs9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((tua) gs9Var.c).h();
            return;
        }
        this.b = false;
    }
}
