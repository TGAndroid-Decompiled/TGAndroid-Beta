package defpackage;

import android.view.View;
public final class tn0 implements fe, st7, l05 {
    public final my0 a;

    public tn0(my0 my0Var) {
        this.a = my0Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        return this.a.Z(t5dVar);
    }

    @Override
    public final int i() {
        return brb.v0(brb.h5, this.a.J0);
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.a.dismiss();
        uy4.g1(false, null);
    }
}
