package defpackage;

import android.view.View;
import java.io.Serializable;
public final class tuc implements iyc, jyc {
    public final uuc a;

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(htcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((htc) obj, (View) obj2);
    }
}
