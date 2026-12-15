package defpackage;

import android.view.View;
public final class f5a extends ve3 {
    @Override
    public final boolean r(fh9 fh9Var, p99 p99Var, int i, int i2, int i3, int i4) {
        l5a l5aVar;
        k5a k5aVar;
        View view = fh9Var.a;
        if ((view instanceof l5a) && (k5aVar = (l5aVar = (l5a) view).a) != null) {
            k5aVar.h = k5aVar.M;
            k5aVar.f = k5aVar.N;
            k5aVar.g = k5aVar.O;
            l5aVar.b.e(true, 0.0f);
            l5aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(fh9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(fh9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ue3(fh9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(fh9 fh9Var) {
        return true;
    }
}
