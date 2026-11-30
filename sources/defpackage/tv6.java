package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class tv6 extends cg3 {
    public boolean B0 = false;
    public dp C0;
    public hx6 D0;

    public tv6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            pw6 pw6Var = new pw6(n());
            this.C0 = pw6Var;
            Q();
            pw6Var.f(this.D0);
        } else {
            sv6 sv6Var = new sv6(n());
            this.C0 = sv6Var;
            Q();
            sv6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        hx6 hx6Var = this.D0;
        if (hx6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                hx6Var = hx6.b(bundle.getBundle("selector"));
                this.D0 = hx6Var;
            }
            if (hx6Var == null) {
                this.D0 = hx6.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            pw6 pw6Var = (pw6) dpVar;
            Context context = pw6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = jwe.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            pw6Var.getWindow().setLayout(a, i);
            return;
        }
        sv6 sv6Var = (sv6) dpVar;
        sv6Var.getWindow().setLayout(jwe.a(sv6Var.getContext()), -2);
    }
}
