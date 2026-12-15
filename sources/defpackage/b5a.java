package defpackage;

import android.view.View;
public final class b5a extends ve3 {
    @Override
    public final boolean r(bh9 bh9Var, l99 l99Var, int i, int i2, int i3, int i4) {
        h5a h5aVar;
        g5a g5aVar;
        View view = bh9Var.a;
        if ((view instanceof h5a) && (g5aVar = (h5aVar = (h5a) view).a) != null) {
            g5aVar.h = g5aVar.M;
            g5aVar.f = g5aVar.N;
            g5aVar.g = g5aVar.O;
            h5aVar.b.e(true, 0.0f);
            h5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(bh9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(bh9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ue3(bh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(bh9 bh9Var) {
        return true;
    }
}
