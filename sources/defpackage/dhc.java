package defpackage;

import android.graphics.Point;
import android.view.View;
public final class dhc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final gq9 c;

    public dhc(gq9 gq9Var, View view) {
        this.c = gq9Var;
        qsa qsaVar = new qsa((Object) view, (zl4) qsa.p, 0.0f);
        gq9Var.c = qsaVar;
        qsaVar.m.a(1.0f);
        ((qsa) gq9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = hm.q;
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
            gq9 gq9Var = this.c;
            ((qsa) gq9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((qsa) gq9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((qsa) gq9Var.c).h();
            return;
        }
        this.b = false;
    }
}
