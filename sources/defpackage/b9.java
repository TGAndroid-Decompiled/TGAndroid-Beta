package defpackage;

import android.content.Context;
import android.view.View;
public final class b9 extends u87 {
    public final byte l = 1;
    public final e9 m;

    public b9(e9 e9Var, Context context, unb unbVar, View view) {
        super(context, unbVar, view, false, 2130968608, 0);
        this.m = e9Var;
        if ((unbVar.A.x & 32) != 32) {
            View view2 = e9Var.r;
            this.e = view2 == null ? (View) e9Var.n : view2;
        }
        vv9 vv9Var = e9Var.N;
        this.h = vv9Var;
        r87 r87Var = this.i;
        if (r87Var != null) {
            r87Var.h(vv9Var);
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
                h87 h87Var = e9Var.c;
                if (h87Var != null) {
                    h87Var.c(true);
                }
                e9Var.J = null;
                super.c();
                return;
        }
    }

    public b9(e9 e9Var, Context context, h87 h87Var, View view) {
        super(context, h87Var, view, true, 2130968608, 0);
        this.m = e9Var;
        this.f = 8388613;
        vv9 vv9Var = e9Var.N;
        this.h = vv9Var;
        r87 r87Var = this.i;
        if (r87Var != null) {
            r87Var.h(vv9Var);
        }
    }
}
