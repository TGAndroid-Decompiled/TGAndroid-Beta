package defpackage;

import android.view.View;
public final class f4a extends je3 {
    @Override
    public final boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4) {
        l4a l4aVar;
        k4a k4aVar;
        View view = ig9Var.a;
        if ((view instanceof l4a) && (k4aVar = (l4aVar = (l4a) view).a) != null) {
            k4aVar.h = k4aVar.M;
            k4aVar.f = k4aVar.N;
            k4aVar.g = k4aVar.O;
            l4aVar.b.e(true, 0.0f);
            l4aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ig9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ig9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ie3(ig9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(ig9 ig9Var) {
        return true;
    }
}
