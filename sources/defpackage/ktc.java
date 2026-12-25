package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ktc implements axc, bxc {
    public final ltc a;

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(yrcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((yrc) obj, (View) obj2);
    }
}
