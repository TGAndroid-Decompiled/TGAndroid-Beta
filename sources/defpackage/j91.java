package defpackage;

import android.view.View;
import java.io.Serializable;
public final class j91 implements qhc, rhc, uv7 {
    public final w91 a;

    public j91(w91 w91Var) {
        this.a = w91Var;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = fdcVar.H;
        if (obj instanceof t91) {
            this.a.Z(((t91) obj).c, (s91) view);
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
        this.a.i0((fdc) obj, (View) obj2);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        return this.a.onInsetsInternal(view, e8dVar);
    }
}
