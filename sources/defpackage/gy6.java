package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class gy6 extends nh3 {
    public boolean E0 = false;
    public rq F0;
    public rz6 G0;

    public gy6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            az6 az6Var = new az6(n());
            this.F0 = az6Var;
            Q();
            az6Var.f(this.G0);
        } else {
            fy6 fy6Var = new fy6(n());
            this.F0 = fy6Var;
            Q();
            fy6Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        rz6 rz6Var = this.G0;
        if (rz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                rz6Var = rz6.b(bundle.getBundle("selector"));
                this.G0 = rz6Var;
            }
            if (rz6Var == null) {
                this.G0 = rz6.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar == null) {
            return;
        }
        int i = -2;
        if (this.E0) {
            az6 az6Var = (az6) rqVar;
            Context context = az6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = u3i.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            az6Var.getWindow().setLayout(a, i);
            return;
        }
        fy6 fy6Var = (fy6) rqVar;
        fy6Var.getWindow().setLayout(u3i.a(fy6Var.getContext()), -2);
    }
}
