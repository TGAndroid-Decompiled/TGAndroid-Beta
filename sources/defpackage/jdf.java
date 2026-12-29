package defpackage;

import android.graphics.Point;
import android.view.View;
public final class jdf implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final cc7 c;

    public jdf(cc7 cc7Var, View view) {
        this.c = cc7Var;
        sza szaVar = new sza((Object) view, (np4) sza.p, 0.0f);
        cc7Var.c = szaVar;
        szaVar.m.a(1.0f);
        ((sza) cc7Var.c).m.b(350.0f);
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
            cc7 cc7Var = this.c;
            ((sza) cc7Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((sza) cc7Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((sza) cc7Var.c).h();
            return;
        }
        this.b = false;
    }
}
