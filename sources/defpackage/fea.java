package defpackage;

import android.view.View;
public final class fea extends lh3 {
    @Override
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
        lea leaVar;
        kea keaVar;
        View view = pp9Var.a;
        if ((view instanceof lea) && (keaVar = (leaVar = (lea) view).a) != null) {
            keaVar.h = keaVar.M;
            keaVar.f = keaVar.N;
            keaVar.g = keaVar.O;
            leaVar.b.f(true, 0.0f);
            leaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(pp9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(pp9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new kh3(pp9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(pp9 pp9Var) {
        return true;
    }
}
