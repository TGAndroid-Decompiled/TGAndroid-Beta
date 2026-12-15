package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends y87 {
    public final byte l = 0;
    public final e9 m;

    public b9(e9 e9Var, Context context, eob eobVar, View view) {
        super(context, eobVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((eobVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        zv9 zv9Var = e9Var.N;
        this.h = zv9Var;
        v87 v87Var = this.i;
        if (v87Var != null) {
            v87Var.h(zv9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.K = null;
                super.c();
                return;
            default:
                l87 l87Var = e9Var.c;
                if (l87Var != null) {
                    l87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, l87 l87Var, View view) {
        super(context, l87Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        zv9 zv9Var = e9Var.N;
        this.h = zv9Var;
        v87 v87Var = this.i;
        if (v87Var != null) {
            v87Var.h(zv9Var);
        }
    }
}
