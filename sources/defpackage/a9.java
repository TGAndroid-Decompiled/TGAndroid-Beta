package defpackage;

import android.content.Context;
import android.view.View;
public final class a9 extends h77 {
    public final byte l = 0;
    public final d9 m;

    public a9(d9 d9Var, Context context, rlb rlbVar, View view) {
        super(context, rlbVar, view, false, 2130968608, 0);
        this.m = d9Var;
        if ((rlbVar.A.x & 32) != 32) {
            View view2 = d9Var.r;
            this.e = view2 == null ? (View) d9Var.n : view2;
        }
        bu9 bu9Var = d9Var.N;
        this.h = bu9Var;
        e77 e77Var = this.i;
        if (e77Var != null) {
            e77Var.h(bu9Var);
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
                u67 u67Var = d9Var.c;
                if (u67Var != null) {
                    u67Var.c(true);
                }
                d9Var.J = null;
                super.c();
                return;
        }
    }

    public a9(d9 d9Var, Context context, u67 u67Var, View view) {
        super(context, u67Var, view, true, 2130968608, 0);
        this.m = d9Var;
        this.f = 8388613;
        bu9 bu9Var = d9Var.N;
        this.h = bu9Var;
        e77 e77Var = this.i;
        if (e77Var != null) {
            e77Var.h(bu9Var);
        }
    }
}
