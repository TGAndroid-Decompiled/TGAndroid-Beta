package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class a87 extends hm3 {
    public boolean E0 = false;
    public er F0;
    public n97 G0;

    public a87() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            v87 v87Var = new v87(n());
            this.F0 = v87Var;
            Q();
            v87Var.f(this.G0);
        } else {
            z77 z77Var = new z77(n());
            this.F0 = z77Var;
            Q();
            z77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        n97 n97Var = this.G0;
        if (n97Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                n97Var = n97.b(bundle.getBundle("selector"));
                this.G0 = n97Var;
            }
            if (n97Var == null) {
                this.G0 = n97.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.Y = true;
        er erVar = this.F0;
        if (erVar == null) {
            return;
        }
        int i = -2;
        if (this.E0) {
            v87 v87Var = (v87) erVar;
            Context context = v87Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = zhf.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            v87Var.getWindow().setLayout(a, i);
            return;
        }
        z77 z77Var = (z77) erVar;
        z77Var.getWindow().setLayout(zhf.a(z77Var.getContext()), -2);
    }
}
