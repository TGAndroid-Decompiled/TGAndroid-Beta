package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends of7 {
    public final byte l = 1;
    public final e9 m;

    public b9(e9 e9Var, Context context, cxb cxbVar, View view) {
        super(context, cxbVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((cxbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        m3a m3aVar = e9Var.Q;
        this.h = m3aVar;
        lf7 lf7Var = this.i;
        if (lf7Var != null) {
            lf7Var.h(m3aVar);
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
                bf7 bf7Var = e9Var.c;
                if (bf7Var != null) {
                    bf7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, bf7 bf7Var, View view) {
        super(context, bf7Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        m3a m3aVar = e9Var.Q;
        this.h = m3aVar;
        lf7 lf7Var = this.i;
        if (lf7Var != null) {
            lf7Var.h(m3aVar);
        }
    }
}
