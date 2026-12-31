package defpackage;

import android.view.View;
public final class mo0 implements te, lx7, g35 {
    public final sy0 a;

    public mo0(sy0 sy0Var) {
        this.a = sy0Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        return this.a.V(qbgVar);
    }

    @Override
    public final int h() {
        return ave.u0(ave.b5, this.a.K0);
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.dismiss();
        i15.c1(false, null);
    }
}
