package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ab1 implements wvc, xvc, i68 {
    public final nb1 a;

    public ab1(nb1 nb1Var) {
        this.a = nb1Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        return this.a.onInsetsInternal(view, codVar);
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = zqcVar.H;
        if (obj instanceof kb1) {
            this.a.h0(((kb1) obj).c, (jb1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.q0((zqc) obj, (View) obj2);
    }
}
