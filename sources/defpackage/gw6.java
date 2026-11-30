package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class gw6 extends cg3 {
    public boolean B0 = false;
    public dp C0;
    public hx6 D0;

    public gw6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        dp dpVar = this.C0;
        if (dpVar != null && !this.B0) {
            ((fw6) dpVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            ax6 ax6Var = new ax6(n());
            this.C0 = ax6Var;
            ax6Var.i(this.D0);
        } else {
            this.C0 = new fw6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar != null) {
            if (this.B0) {
                ((ax6) dpVar).j();
            } else {
                ((fw6) dpVar).s();
            }
        }
    }
}
