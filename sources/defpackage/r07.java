package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class r07 extends oi3 {
    public boolean B0 = false;
    public dq C0;
    public d27 D0;

    public r07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            m17 m17Var = new m17(n());
            this.C0 = m17Var;
            Q();
            m17Var.f(this.D0);
        } else {
            q07 q07Var = new q07(n());
            this.C0 = q07Var;
            Q();
            q07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        d27 d27Var = this.D0;
        if (d27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                d27Var = d27.b(bundle.getBundle("selector"));
                this.D0 = d27Var;
            }
            if (d27Var == null) {
                this.D0 = d27.c;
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
            m17 m17Var = (m17) dqVar;
            Context context = m17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = i4f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            m17Var.getWindow().setLayout(a, i);
            return;
        }
        q07 q07Var = (q07) dqVar;
        q07Var.getWindow().setLayout(i4f.a(q07Var.getContext()), -2);
    }
}
