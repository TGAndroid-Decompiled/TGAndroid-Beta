package defpackage;

import android.view.View;
import java.io.Serializable;
public final class h99 implements b8f, c8f {
    public final m99 a;

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (d3fVar.a == 16) {
            Object obj = d3fVar.H;
            if (!(obj instanceof p99) || !((p99) obj).g) {
                this.a.q0(d3fVar, view);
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
        this.a.o0((d3f) obj, (View) obj2);
    }
}
