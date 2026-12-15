package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class d17 extends oi3 {
    public boolean B0 = false;
    public dq C0;
    public d27 D0;

    public d17() {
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
            ((c17) dqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            x17 x17Var = new x17(n());
            this.C0 = x17Var;
            x17Var.i(this.D0);
        } else {
            this.C0 = new c17(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((x17) dqVar).j();
            } else {
                ((c17) dqVar).s();
            }
        }
    }
}
