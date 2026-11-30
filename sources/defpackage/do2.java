package defpackage;

import android.view.View;
import java.io.Serializable;
public final class do2 implements efc, ffc, it7, jg7 {
    public final go2 a;

    public do2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override
    public final void A(boolean z) {
        go2 go2Var = this.a;
        go2Var.finishFragment();
        go2Var.getNotificationCenter().k(ep7.K2, Long.valueOf(-go2Var.c), null, go2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        lr5 f = i5dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return i5d.b;
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(tacVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((tac) obj);
    }
}
