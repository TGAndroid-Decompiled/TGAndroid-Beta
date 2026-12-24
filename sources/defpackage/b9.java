package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends dg7 {
    public final byte l = 0;
    public final e9 m;

    public b9(e9 e9Var, Context context, hyb hybVar, View view) {
        super(context, hybVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((hybVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        n4a n4aVar = e9Var.Q;
        this.h = n4aVar;
        ag7 ag7Var = this.i;
        if (ag7Var != null) {
            ag7Var.h(n4aVar);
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
                qf7 qf7Var = e9Var.c;
                if (qf7Var != null) {
                    qf7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, qf7 qf7Var, View view) {
        super(context, qf7Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        n4a n4aVar = e9Var.Q;
        this.h = n4aVar;
        ag7 ag7Var = this.i;
        if (ag7Var != null) {
            ag7Var.h(n4aVar);
        }
    }
}
