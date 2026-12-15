package defpackage;

import android.view.View;
public final class is7 implements gf9, vz7 {
    public final mt7 a;

    public is7(mt7 mt7Var) {
        this.a = mt7Var;
    }

    @Override
    public final void e() {
        this.a.f2();
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        int i = I0.d;
        mt7 mt7Var = this.a;
        mt7Var.H = i;
        mt7Var.Q = nddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        mt7Var.a2(false);
        view.post(new ls7(mt7Var, (byte) 2));
        return ndd.b;
    }
}
