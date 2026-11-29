package defpackage;

import android.view.View;
import java.io.Serializable;
public final class occ implements pfc, qfc {
    public final pcc a;

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(ebcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((ebc) obj, (View) obj2);
    }
}
