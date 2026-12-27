package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class t77 extends am3 {
    public boolean E0 = false;
    public cr F0;
    public f97 G0;

    public t77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            o87 o87Var = new o87(n());
            this.F0 = o87Var;
            Q();
            o87Var.f(this.G0);
        } else {
            s77 s77Var = new s77(n());
            this.F0 = s77Var;
            Q();
            s77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        f97 f97Var = this.G0;
        if (f97Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                f97Var = f97.b(bundle.getBundle("selector"));
                this.G0 = f97Var;
            }
            if (f97Var == null) {
                this.G0 = f97.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.Y = true;
        cr crVar = this.F0;
        if (crVar == null) {
            return;
        }
        int i = -2;
        if (this.E0) {
            o87 o87Var = (o87) crVar;
            Context context = o87Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = g1h.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            o87Var.getWindow().setLayout(a, i);
            return;
        }
        s77 s77Var = (s77) crVar;
        s77Var.getWindow().setLayout(g1h.a(s77Var.getContext()), -2);
    }
}
