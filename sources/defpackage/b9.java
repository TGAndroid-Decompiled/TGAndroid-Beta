package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends qe7 {
    public final byte l = 1;
    public final e9 m;

    public b9(e9 e9Var, Context context, gwb gwbVar, View view) {
        super(context, gwbVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((gwbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        y2a y2aVar = e9Var.Q;
        this.h = y2aVar;
        ne7 ne7Var = this.i;
        if (ne7Var != null) {
            ne7Var.h(y2aVar);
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
                de7 de7Var = e9Var.c;
                if (de7Var != null) {
                    de7Var.c(true);
                }
                e9Var.M = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, de7 de7Var, View view) {
        super(context, de7Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        y2a y2aVar = e9Var.Q;
        this.h = y2aVar;
        ne7 ne7Var = this.i;
        if (ne7Var != null) {
            ne7Var.h(y2aVar);
        }
    }
}
