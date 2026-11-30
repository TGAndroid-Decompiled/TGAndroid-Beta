package defpackage;

import android.view.View;
public final class cd5 implements pr4, ed, it7 {
    public final byte a;
    public final pd5 b;

    public cd5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        int i = gl.I0(i5dVar, false).d;
        pd5 pd5Var = this.b;
        pd5Var.n0 = i;
        c81 c81Var = pd5Var.G;
        if (c81Var != null) {
            c81Var.setPadding(0, 0, 0, i);
        }
        pd5Var.j0();
        pd5Var.h0();
        return i5d.b;
    }

    @Override
    public final void a(int i) {
        pd5 pd5Var = this.b;
        pd5Var.b.a(Math.min(i, pd5Var.d0));
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 1:
                pd5Var.q0();
                return;
            default:
                pd5Var.finishFragment();
                return;
        }
    }
}
