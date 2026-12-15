package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class g17 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public g27 D0;

    public g17() {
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
            ((f17) dqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            a27 a27Var = new a27(n());
            this.C0 = a27Var;
            a27Var.i(this.D0);
        } else {
            this.C0 = new f17(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((a27) dqVar).j();
            } else {
                ((f17) dqVar).s();
            }
        }
    }
}
