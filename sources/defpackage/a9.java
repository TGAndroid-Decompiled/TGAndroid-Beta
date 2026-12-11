package defpackage;

import android.content.Context;
import android.view.View;
public final class a9 extends z77 {
    public final byte l = 0;
    public final d9 m;

    public a9(d9 d9Var, Context context, imb imbVar, View view) {
        super(context, imbVar, view, false, 2130968608, 0);
        this.m = d9Var;
        if ((imbVar.A.x & 32) != 32) {
            View view2 = d9Var.r;
            this.e = view2 == null ? (View) d9Var.n : view2;
        }
        ou9 ou9Var = d9Var.N;
        this.h = ou9Var;
        w77 w77Var = this.i;
        if (w77Var != null) {
            w77Var.h(ou9Var);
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
                m77 m77Var = d9Var.c;
                if (m77Var != null) {
                    m77Var.c(true);
                }
                d9Var.J = null;
                super.c();
                return;
        }
    }

    public a9(d9 d9Var, Context context, m77 m77Var, View view) {
        super(context, m77Var, view, true, 2130968608, 0);
        this.m = d9Var;
        this.f = 8388613;
        ou9 ou9Var = d9Var.N;
        this.h = ou9Var;
        w77 w77Var = this.i;
        if (w77Var != null) {
            w77Var.h(ou9Var);
        }
    }
}
