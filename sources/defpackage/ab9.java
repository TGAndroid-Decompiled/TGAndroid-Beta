package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ab9 implements sbf, tbf {
    public final fb9 a;

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (v6fVar.a == 16) {
            Object obj = v6fVar.H;
            if (!(obj instanceof ib9) || !((ib9) obj).g) {
                this.a.q0(v6fVar, view);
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
        this.a.o0((v6f) obj, (View) obj2);
    }
}
