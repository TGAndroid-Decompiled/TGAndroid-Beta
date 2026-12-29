package defpackage;

import android.view.View;
import java.io.Serializable;
public final class g8f implements sbf, tbf {
    public final i8f a;

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(v6fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((v6f) obj, (View) obj2);
    }
}
