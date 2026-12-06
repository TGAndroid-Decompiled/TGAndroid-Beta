package defpackage;

import android.view.View;
public final class k3a extends ee3 {
    @Override
    public final boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
        q3a q3aVar;
        p3a p3aVar;
        View view = ef9Var.a;
        if ((view instanceof q3a) && (p3aVar = (q3aVar = (q3a) view).a) != null) {
            p3aVar.h = p3aVar.M;
            p3aVar.f = p3aVar.N;
            p3aVar.g = p3aVar.O;
            q3aVar.b.e(true, 0.0f);
            q3aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ef9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ef9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new de3(ef9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(ef9 ef9Var) {
        return true;
    }
}
