package defpackage;

import android.view.View;
import java.io.Serializable;
public final class gi9 implements ohe, phe {
    public final li9 a;

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (lceVar.a == 16) {
            Object obj = lceVar.H;
            if (!(obj instanceof oi9) || !((oi9) obj).g) {
                this.a.q0(lceVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.o0((lce) obj, (View) obj2);
    }
}
