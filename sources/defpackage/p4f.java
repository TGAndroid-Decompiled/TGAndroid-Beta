package defpackage;

import android.view.View;
import java.io.Serializable;
public final class p4f implements b8f, c8f {
    public final q4f a;

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(d3fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((d3f) obj, (View) obj2);
    }
}
