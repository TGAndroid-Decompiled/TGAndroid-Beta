package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class tx6 extends yg3 {
    public boolean B0 = false;
    public cp C0;
    public gz6 D0;

    public tx6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            oy6 oy6Var = new oy6(n());
            this.C0 = oy6Var;
            Q();
            oy6Var.f(this.D0);
        } else {
            sx6 sx6Var = new sx6(n());
            this.C0 = sx6Var;
            Q();
            sx6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        gz6 gz6Var = this.D0;
        if (gz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                gz6Var = gz6.b(bundle.getBundle("selector"));
                this.D0 = gz6Var;
            }
            if (gz6Var == null) {
                this.D0 = gz6.c;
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
            oy6 oy6Var = (oy6) cpVar;
            Context context = oy6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = gze.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            oy6Var.getWindow().setLayout(a, i);
            return;
        }
        sx6 sx6Var = (sx6) cpVar;
        sx6Var.getWindow().setLayout(gze.a(sx6Var.getContext()), -2);
    }
}
