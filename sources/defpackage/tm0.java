package defpackage;

import android.view.View;
public final class tm0 implements ed, it7, pz4 {
    public final nx0 a;

    public tm0(nx0 nx0Var) {
        this.a = nx0Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        return this.a.Y(i5dVar);
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.h5, this.a.J0);
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.a.dismiss();
        yx4.g1(false, null);
    }
}
