package defpackage;

import android.view.View;
import java.io.Serializable;
public final class s22 implements pfc, qfc {
    public final y22 a;

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        this.a.P(ebcVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.P((ebc) obj, (View) obj2);
    }
}
