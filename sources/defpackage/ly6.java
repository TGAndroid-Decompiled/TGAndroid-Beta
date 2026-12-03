package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class ly6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public zz6 D0;

    public ly6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            hz6 hz6Var = new hz6(n());
            this.C0 = hz6Var;
            Q();
            hz6Var.f(this.D0);
        } else {
            ky6 ky6Var = new ky6(n());
            this.C0 = ky6Var;
            Q();
            ky6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        zz6 zz6Var = this.D0;
        if (zz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                zz6Var = zz6.b(bundle.getBundle("selector"));
                this.D0 = zz6Var;
            }
            if (zz6Var == null) {
                this.D0 = zz6.c;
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
            hz6 hz6Var = (hz6) ppVar;
            Context context = hz6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = h0f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            hz6Var.getWindow().setLayout(a, i);
            return;
        }
        ky6 ky6Var = (ky6) ppVar;
        ky6Var.getWindow().setLayout(h0f.a(ky6Var.getContext()), -2);
    }
}
