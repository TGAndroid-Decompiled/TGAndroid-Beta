package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class j07 extends ci3 {
    public boolean B0 = false;
    public cq C0;
    public j17 D0;

    public j07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        cq cqVar = this.C0;
        if (cqVar != null && !this.B0) {
            ((i07) cqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            d17 d17Var = new d17(n());
            this.C0 = d17Var;
            d17Var.i(this.D0);
        } else {
            this.C0 = new i07(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar != null) {
            if (this.B0) {
                ((d17) cqVar).j();
            } else {
                ((i07) cqVar).s();
            }
        }
    }
}
