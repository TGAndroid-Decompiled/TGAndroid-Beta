package defpackage;

import android.view.View;
public final class d1a extends fd3 {
    @Override
    public final boolean r(zc9 zc9Var, e59 e59Var, int i, int i2, int i3, int i4) {
        j1a j1aVar;
        i1a i1aVar;
        View view = zc9Var.a;
        if ((view instanceof j1a) && (i1aVar = (j1aVar = (j1a) view).a) != null) {
            i1aVar.h = i1aVar.M;
            i1aVar.f = i1aVar.N;
            i1aVar.g = i1aVar.O;
            j1aVar.b.e(true, 0.0f);
            j1aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(zc9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(zc9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ed3(zc9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(zc9 zc9Var) {
        return true;
    }
}
