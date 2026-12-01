package defpackage;

import android.view.View;
public final class ef5 implements qs4, ed, vv7 {
    public final byte a;
    public final rf5 b;

    public ef5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override
    public final void a(int i) {
        rf5 rf5Var = this.b;
        rf5Var.b.a(Math.min(i, rf5Var.d0));
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        int i = gl.I0(f8dVar, false).d;
        rf5 rf5Var = this.b;
        rf5Var.n0 = i;
        o81 o81Var = rf5Var.G;
        if (o81Var != null) {
            o81Var.setPadding(0, 0, 0, i);
        }
        rf5Var.l0();
        rf5Var.j0();
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 1:
                rf5Var.s0();
                return;
            default:
                rf5Var.finishFragment();
                return;
        }
    }
}
