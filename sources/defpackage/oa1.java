package defpackage;

import android.view.View;
import java.io.Serializable;
public final class oa1 implements b8f, c8f, c08 {
    public final za1 a;

    public oa1(za1 za1Var) {
        this.a = za1Var;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = d3fVar.H;
        if (obj instanceof wa1) {
            this.a.i0(((wa1) obj).c, (va1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.r0((d3f) obj, (View) obj2);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        return this.a.onInsetsInternal(view, g0gVar);
    }
}
