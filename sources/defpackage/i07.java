package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class i07 extends di3 {
    public boolean B0 = false;
    public cq C0;
    public v17 D0;

    public i07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            e17 e17Var = new e17(n());
            this.C0 = e17Var;
            Q();
            e17Var.f(this.D0);
        } else {
            h07 h07Var = new h07(n());
            this.C0 = h07Var;
            Q();
            h07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        v17 v17Var = this.D0;
        if (v17Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                v17Var = v17.b(bundle.getBundle("selector"));
                this.D0 = v17Var;
            }
            if (v17Var == null) {
                this.D0 = v17.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            e17 e17Var = (e17) cqVar;
            Context context = e17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = x2f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            e17Var.getWindow().setLayout(a, i);
            return;
        }
        h07 h07Var = (h07) cqVar;
        h07Var.getWindow().setLayout(x2f.a(h07Var.getContext()), -2);
    }
}
