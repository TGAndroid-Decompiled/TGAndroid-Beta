package defpackage;

import android.view.View;
import java.io.Serializable;
public final class v91 implements nic, oic, kw7 {
    public final ia1 a;

    public v91(ia1 ia1Var) {
        this.a = ia1Var;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = becVar.H;
        if (obj instanceof fa1) {
            this.a.a0(((fa1) obj).c, (ea1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((bec) obj, (View) obj2);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.onInsetsInternal(view, d9dVar);
    }
}
