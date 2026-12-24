package defpackage;

import android.os.Build;
public final class nca implements u45, t45 {
    public final oca a;

    public nca(oca ocaVar) {
        this.a = ocaVar;
    }

    @Override
    public final int i() {
        return p0c.u0(p0c.X5, this.a.H0);
    }

    @Override
    public final void o(int i) {
        oca ocaVar = this.a;
        wt3 wt3Var = ocaVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
            if (q7e.a(i, 4)) {
                wt3Var.h(ocaVar.V0.e());
            }
            wt3Var.e(ocaVar.e2, ocaVar.b.getWidth(), ocaVar.b.getHeight());
        }
    }
}
