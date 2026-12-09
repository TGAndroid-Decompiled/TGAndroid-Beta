package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class v07 extends di3 {
    public boolean B0 = false;
    public cq C0;
    public v17 D0;

    public v07() {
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
            ((u07) cqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            p17 p17Var = new p17(n());
            this.C0 = p17Var;
            p17Var.i(this.D0);
        } else {
            this.C0 = new u07(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar != null) {
            if (this.B0) {
                ((p17) cqVar).j();
            } else {
                ((u07) cqVar).s();
            }
        }
    }
}
