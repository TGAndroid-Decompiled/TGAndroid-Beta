package defpackage;

import android.view.View;
public final class sy9 extends ic3 {
    @Override
    public final boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
        yy9 yy9Var;
        xy9 xy9Var;
        View view = na9Var.a;
        if ((view instanceof yy9) && (xy9Var = (yy9Var = (yy9) view).a) != null) {
            xy9Var.h = xy9Var.M;
            xy9Var.f = xy9Var.N;
            xy9Var.g = xy9Var.O;
            yy9Var.b.e(true, 0.0f);
            yy9Var.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(na9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(na9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new hc3(na9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(na9 na9Var) {
        return true;
    }
}
