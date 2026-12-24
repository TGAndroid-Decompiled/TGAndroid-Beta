package defpackage;

import android.view.View;
import java.io.Serializable;
public final class sb9 implements aqc, bqc {
    public final xb9 a;

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (ykcVar.a == 16) {
            Object obj = ykcVar.H;
            if (!(obj instanceof ac9) || !((ac9) obj).g) {
                this.a.i0(ykcVar, view);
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
        this.a.g0((ykc) obj, (View) obj2);
    }
}
