package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends c67 {
    public final byte l = 0;
    public final e9 m;

    public b9(e9 e9Var, Context context, chb chbVar, View view) {
        super(context, chbVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((chbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        tq9 tq9Var = e9Var.Q;
        this.h = tq9Var;
        z57 z57Var = this.i;
        if (z57Var != null) {
            z57Var.h(tq9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                e9Var.N = null;
                super.c();
                return;
            default:
                p57 p57Var = e9Var.c;
                if (p57Var != null) {
                    p57Var.c(true);
                }
                e9Var.M = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, p57 p57Var, View view) {
        super(context, p57Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        tq9 tq9Var = e9Var.Q;
        this.h = tq9Var;
        z57 z57Var = this.i;
        if (z57Var != null) {
            z57Var.h(tq9Var);
        }
    }
}
