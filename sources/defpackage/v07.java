package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class v07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public h27 D0;

    public v07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            q17 q17Var = new q17(n());
            this.C0 = q17Var;
            Q();
            q17Var.f(this.D0);
        } else {
            u07 u07Var = new u07(n());
            this.C0 = u07Var;
            Q();
            u07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        h27 h27Var = this.D0;
        if (h27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                h27Var = h27.b(bundle.getBundle("selector"));
                this.D0 = h27Var;
            }
            if (h27Var == null) {
                this.D0 = h27.c;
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
            q17 q17Var = (q17) dqVar;
            Context context = q17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = u4f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            q17Var.getWindow().setLayout(a, i);
            return;
        }
        u07 u07Var = (u07) dqVar;
        u07Var.getWindow().setLayout(u4f.a(u07Var.getContext()), -2);
    }
}
