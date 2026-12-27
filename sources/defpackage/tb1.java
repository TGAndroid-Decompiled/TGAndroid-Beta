package defpackage;

import android.view.View;
import java.io.Serializable;
public final class tb1 implements ohe, phe, s78 {
    public final gc1 a;

    public tb1(gc1 gc1Var) {
        this.a = gc1Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        return this.a.onInsetsInternal(view, w9fVar);
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = lceVar.H;
        if (obj instanceof dc1) {
            this.a.i0(((dc1) obj).c, (cc1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.r0((lce) obj, (View) obj2);
    }
}
