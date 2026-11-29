package defpackage;

import android.view.View;
public final class bz9 extends hd3 {
    @Override
    public final boolean r(xa9 xa9Var, b39 b39Var, int i, int i2, int i3, int i4) {
        hz9 hz9Var;
        gz9 gz9Var;
        View view = xa9Var.a;
        if ((view instanceof hz9) && (gz9Var = (hz9Var = (hz9) view).a) != null) {
            gz9Var.h = gz9Var.M;
            gz9Var.f = gz9Var.N;
            gz9Var.g = gz9Var.O;
            hz9Var.b.e(true, 0.0f);
            hz9Var.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(xa9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(xa9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new gd3(xa9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(xa9 xa9Var) {
        return true;
    }
}
