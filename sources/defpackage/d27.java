package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class d27 extends dj3 {
    public boolean E0 = false;
    public pq F0;
    public p37 G0;

    public d27() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            x27 x27Var = new x27(n());
            this.F0 = x27Var;
            Q();
            x27Var.f(this.G0);
        } else {
            c27 c27Var = new c27(n());
            this.F0 = c27Var;
            Q();
            c27Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        p37 p37Var = this.G0;
        if (p37Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                p37Var = p37.b(bundle.getBundle("selector"));
                this.G0 = p37Var;
            }
            if (p37Var == null) {
                this.G0 = p37.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.Y = true;
        pq pqVar = this.F0;
        if (pqVar == null) {
            return;
        }
        int i = -2;
        if (this.E0) {
            x27 x27Var = (x27) pqVar;
            Context context = x27Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = svh.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            x27Var.getWindow().setLayout(a, i);
            return;
        }
        c27 c27Var = (c27) pqVar;
        c27Var.getWindow().setLayout(svh.a(c27Var.getContext()), -2);
    }
}
