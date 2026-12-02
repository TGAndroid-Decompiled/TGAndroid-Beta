package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class my6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public a07 D0;

    public my6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            iz6 iz6Var = new iz6(n());
            this.C0 = iz6Var;
            Q();
            iz6Var.f(this.D0);
        } else {
            ly6 ly6Var = new ly6(n());
            this.C0 = ly6Var;
            Q();
            ly6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        a07 a07Var = this.D0;
        if (a07Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                a07Var = a07.b(bundle.getBundle("selector"));
                this.D0 = a07Var;
            }
            if (a07Var == null) {
                this.D0 = a07.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            iz6 iz6Var = (iz6) ppVar;
            Context context = iz6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = i0f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            iz6Var.getWindow().setLayout(a, i);
            return;
        }
        ly6 ly6Var = (ly6) ppVar;
        ly6Var.getWindow().setLayout(i0f.a(ly6Var.getContext()), -2);
    }
}
