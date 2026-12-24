package defpackage;

import android.view.View;
public final class nea extends th3 {
    @Override
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
        tea teaVar;
        sea seaVar;
        View view = vp9Var.a;
        if ((view instanceof tea) && (seaVar = (teaVar = (tea) view).a) != null) {
            seaVar.h = seaVar.M;
            seaVar.f = seaVar.N;
            seaVar.g = seaVar.O;
            teaVar.b.f(true, 0.0f);
            teaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vp9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(vp9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new sh3(vp9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(vp9 vp9Var) {
        return true;
    }
}
