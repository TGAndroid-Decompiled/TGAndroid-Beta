package defpackage;

import android.view.View;
import java.io.Serializable;
public final class fs2 implements ohe, phe, s78, rs7 {
    public final is2 a;

    public fs2(is2 is2Var) {
        this.a = is2Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 f = w9fVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return w9f.b;
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(lceVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((lce) obj);
    }

    @Override
    public final void p(boolean z) {
        is2 is2Var = this.a;
        is2Var.finishFragment();
        is2Var.getNotificationCenter().k(e38.L2, Long.valueOf(-is2Var.c), null, is2Var.M, Boolean.valueOf(z));
    }
}
