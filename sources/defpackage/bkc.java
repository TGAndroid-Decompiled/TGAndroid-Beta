package defpackage;

import android.graphics.Point;
import android.view.View;
public final class bkc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final xs9 c;

    public bkc(xs9 xs9Var, View view) {
        this.c = xs9Var;
        mva mvaVar = new mva((Object) view, (mn4) mva.p, 0.0f);
        xs9Var.c = mvaVar;
        mvaVar.m.a(1.0f);
        ((mva) xs9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = ol.q;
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
            xs9 xs9Var = this.c;
            ((mva) xs9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((mva) xs9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((mva) xs9Var.c).h();
            return;
        }
        this.b = false;
    }
}
