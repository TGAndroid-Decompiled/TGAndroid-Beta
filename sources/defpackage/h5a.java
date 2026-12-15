package defpackage;

import android.view.View;
public final class h5a extends ve3 {
    @Override
    public final boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4) {
        n5a n5aVar;
        m5a m5aVar;
        View view = hh9Var.a;
        if ((view instanceof n5a) && (m5aVar = (n5aVar = (n5a) view).a) != null) {
            m5aVar.h = m5aVar.M;
            m5aVar.f = m5aVar.N;
            m5aVar.g = m5aVar.O;
            n5aVar.b.e(true, 0.0f);
            n5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(hh9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(hh9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ue3(hh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(hh9 hh9Var) {
        return true;
    }
}
