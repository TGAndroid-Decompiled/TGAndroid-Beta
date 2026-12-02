package defpackage;

import android.view.View;
import java.io.Serializable;
public final class c69 implements oic, pic {
    public final h69 a;

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (cecVar.a == 16) {
            Object obj = cecVar.H;
            if (!(obj instanceof k69) || !((k69) obj).g) {
                this.a.i0(cecVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((cec) obj, (View) obj2);
    }
}
