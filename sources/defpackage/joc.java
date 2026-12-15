package defpackage;

import android.graphics.Point;
import android.view.View;
public final class joc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final bn9 c;

    public joc(bn9 bn9Var, View view) {
        this.c = bn9Var;
        mza mzaVar = new mza((Object) view, (so4) mza.p, 0.0f);
        bn9Var.c = mzaVar;
        mzaVar.m.a(1.0f);
        ((mza) bn9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = bm.q;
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
            bn9 bn9Var = this.c;
            ((mza) bn9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((mza) bn9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((mza) bn9Var.c).h();
            return;
        }
        this.b = false;
    }
}
