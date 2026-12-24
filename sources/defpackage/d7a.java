package defpackage;

import android.view.View;
public final class d7a extends qe3 {
    @Override
    public final boolean r(cj9 cj9Var, mb9 mb9Var, int i, int i2, int i3, int i4) {
        j7a j7aVar;
        i7a i7aVar;
        View view = cj9Var.a;
        if ((view instanceof j7a) && (i7aVar = (j7aVar = (j7a) view).a) != null) {
            i7aVar.h = i7aVar.M;
            i7aVar.f = i7aVar.N;
            i7aVar.g = i7aVar.O;
            j7aVar.b.f(true, 0.0f);
            j7aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(cj9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(cj9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new pe3(cj9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(cj9 cj9Var) {
        return true;
    }
}
