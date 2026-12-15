package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends a97 {
    public final byte l = 0;
    public final e9 m;

    public b9(e9 e9Var, Context context, gob gobVar, View view) {
        super(context, gobVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((gobVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        bw9 bw9Var = e9Var.N;
        this.h = bw9Var;
        x87 x87Var = this.i;
        if (x87Var != null) {
            x87Var.h(bw9Var);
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
                n87 n87Var = e9Var.c;
                if (n87Var != null) {
                    n87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, n87 n87Var, View view) {
        super(context, n87Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        bw9 bw9Var = e9Var.N;
        this.h = bw9Var;
        x87 x87Var = this.i;
        if (x87Var != null) {
            x87Var.h(bw9Var);
        }
    }
}
