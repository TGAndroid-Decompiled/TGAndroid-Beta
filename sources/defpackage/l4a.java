package defpackage;

import android.view.View;
public final class l4a extends qe3 {
    @Override
    public final boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4) {
        q4a q4aVar;
        p4a p4aVar;
        View view = kg9Var.a;
        if ((view instanceof q4a) && (p4aVar = (q4aVar = (q4a) view).a) != null) {
            p4aVar.h = p4aVar.M;
            p4aVar.f = p4aVar.N;
            p4aVar.g = p4aVar.O;
            q4aVar.b.f(true, 0.0f);
            q4aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(kg9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(kg9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new pe3(kg9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(kg9 kg9Var) {
        return true;
    }
}
