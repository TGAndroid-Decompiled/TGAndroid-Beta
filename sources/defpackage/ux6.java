package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class ux6 extends yg3 {
    public boolean B0 = false;
    public cp C0;
    public hz6 D0;

    public ux6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            py6 py6Var = new py6(n());
            this.C0 = py6Var;
            Q();
            py6Var.f(this.D0);
        } else {
            tx6 tx6Var = new tx6(n());
            this.C0 = tx6Var;
            Q();
            tx6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        hz6 hz6Var = this.D0;
        if (hz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                hz6Var = hz6.b(bundle.getBundle("selector"));
                this.D0 = hz6Var;
            }
            if (hz6Var == null) {
                this.D0 = hz6.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        cp cpVar = this.C0;
        if (cpVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            py6 py6Var = (py6) cpVar;
            Context context = py6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = jze.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            py6Var.getWindow().setLayout(a, i);
            return;
        }
        tx6 tx6Var = (tx6) cpVar;
        tx6Var.getWindow().setLayout(jze.a(tx6Var.getContext()), -2);
    }
}
