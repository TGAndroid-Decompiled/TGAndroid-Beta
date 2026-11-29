package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class ax6 extends ch3 {
    public boolean B0 = false;
    public dq C0;
    public ay6 D0;

    public ax6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        dq dqVar = this.C0;
        if (dqVar != null && !this.B0) {
            ((zw6) dqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            ux6 ux6Var = new ux6(n());
            this.C0 = ux6Var;
            ux6Var.i(this.D0);
        } else {
            this.C0 = new zw6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((ux6) dqVar).j();
            } else {
                ((zw6) dqVar).s();
            }
        }
    }
}
