package defpackage;

import android.view.View;
public final class nda extends rh3 {
    @Override
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
        tda tdaVar;
        sda sdaVar;
        View view = vo9Var.a;
        if ((view instanceof tda) && (sdaVar = (tdaVar = (tda) view).a) != null) {
            sdaVar.h = sdaVar.M;
            sdaVar.f = sdaVar.N;
            sdaVar.g = sdaVar.O;
            tdaVar.b.f(true, 0.0f);
            tdaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vo9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(vo9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new qh3(vo9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(vo9 vo9Var) {
        return true;
    }
}
