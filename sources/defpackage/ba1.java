package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ba1 implements wjf, xjf, lx7 {
    public final la1 a;

    public ba1(la1 la1Var) {
        this.a = la1Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        return this.a.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = affVar.H;
        if (obj instanceof ia1) {
            this.a.f0(((ia1) obj).c, (ha1) view);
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
        this.a.q0((aff) obj, (View) obj2);
    }
}
