package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ga1 implements elc, flc, gz7 {
    public final ta1 a;

    public ga1(ta1 ta1Var) {
        this.a = ta1Var;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        return this.a.onInsetsInternal(view, sbdVar);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((sgc) obj, (View) obj2);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = sgcVar.H;
        if (obj instanceof qa1) {
            this.a.a0(((qa1) obj).c, (pa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
