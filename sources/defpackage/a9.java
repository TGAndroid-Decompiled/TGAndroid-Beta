package defpackage;

import android.content.Context;
import android.view.View;
public final class a9 extends l87 {
    public final byte l = 0;
    public final d9 m;

    public a9(d9 d9Var, Context context, nmb nmbVar, View view) {
        super(context, nmbVar, view, false, 2130968608, 0);
        this.m = d9Var;
        if ((nmbVar.A.x & 32) != 32) {
            View view2 = d9Var.r;
            this.e = view2 == null ? (View) d9Var.n : view2;
        }
        xu9 xu9Var = d9Var.N;
        this.h = xu9Var;
        i87 i87Var = this.i;
        if (i87Var != null) {
            i87Var.h(xu9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        d9 d9Var = this.m;
        switch (b) {
            case 0:
                d9Var.K = null;
                super.c();
                return;
            default:
                y77 y77Var = d9Var.c;
                if (y77Var != null) {
                    y77Var.c(true);
                }
                d9Var.J = null;
                super.c();
                return;
        }
    }

    public a9(d9 d9Var, Context context, y77 y77Var, View view) {
        super(context, y77Var, view, true, 2130968608, 0);
        this.m = d9Var;
        this.f = 8388613;
        xu9 xu9Var = d9Var.N;
        this.h = xu9Var;
        i87 i87Var = this.i;
        if (i87Var != null) {
            i87Var.h(xu9Var);
        }
    }
}
