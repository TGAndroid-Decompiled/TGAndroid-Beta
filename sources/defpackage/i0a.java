package defpackage;

import android.view.View;
public final class i0a extends ad3 {
    @Override
    public final boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
        m0a m0aVar;
        l0a l0aVar;
        View view = rc9Var.a;
        if ((view instanceof m0a) && (l0aVar = (m0aVar = (m0a) view).a) != null) {
            l0aVar.h = l0aVar.M;
            l0aVar.f = l0aVar.N;
            l0aVar.g = l0aVar.O;
            m0aVar.b.f(true, 0.0f);
            m0aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(rc9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(rc9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new zc3(rc9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(rc9 rc9Var) {
        return true;
    }
}
