package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class u07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public g27 D0;

    public u07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            p17 p17Var = new p17(n());
            this.C0 = p17Var;
            Q();
            p17Var.f(this.D0);
        } else {
            t07 t07Var = new t07(n());
            this.C0 = t07Var;
            Q();
            t07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        g27 g27Var = this.D0;
        if (g27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                g27Var = g27.b(bundle.getBundle("selector"));
                this.D0 = g27Var;
            }
            if (g27Var == null) {
                this.D0 = g27.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            p17 p17Var = (p17) dqVar;
            Context context = p17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = s4f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            p17Var.getWindow().setLayout(a, i);
            return;
        }
        t07 t07Var = (t07) dqVar;
        t07Var.getWindow().setLayout(s4f.a(t07Var.getContext()), -2);
    }
}
