package defpackage;

import android.view.View;
public final class ge5 implements ur4, fd, qu7 {
    public final byte a;
    public final te5 b;

    public ge5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        int i = hl.I0(a7dVar, false).d;
        te5 te5Var = this.b;
        te5Var.n0 = i;
        c81 c81Var = te5Var.G;
        if (c81Var != null) {
            c81Var.setPadding(0, 0, 0, i);
        }
        te5Var.k0();
        te5Var.i0();
        return a7d.b;
    }

    @Override
    public final void a(int i) {
        te5 te5Var = this.b;
        te5Var.b.a(Math.min(i, te5Var.d0));
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 1:
                te5Var.r0();
                return;
            default:
                te5Var.finishFragment();
                return;
        }
    }
}
