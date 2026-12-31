package defpackage;

import android.view.View;
import java.io.Serializable;
public final class do2 implements wjf, xjf, lx7, ni7 {
    public final go2 a;

    public do2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 f = qbgVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return qbg.b;
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(affVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((aff) obj);
    }

    @Override
    public final void s(boolean z) {
        go2 go2Var = this.a;
        go2Var.finishFragment();
        go2Var.getNotificationCenter().k(ws7.L2, Long.valueOf(-go2Var.c), null, go2Var.M, Boolean.valueOf(z));
    }
}
