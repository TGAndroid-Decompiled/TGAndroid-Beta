package defpackage;

import android.view.View;
import java.io.Serializable;
public final class pa1 implements sbf, tbf, t18 {
    public final ab1 a;

    public pa1(ab1 ab1Var) {
        this.a = ab1Var;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = v6fVar.H;
        if (obj instanceof xa1) {
            this.a.i0(((xa1) obj).c, (wa1) view);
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
        this.a.r0((v6f) obj, (View) obj2);
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        return this.a.onInsetsInternal(view, b4gVar);
    }
}
