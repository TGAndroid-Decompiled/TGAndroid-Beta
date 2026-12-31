package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class ry6 extends nh3 {
    public boolean E0 = false;
    public rq F0;
    public rz6 G0;

    public ry6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        rq rqVar = this.F0;
        if (rqVar != null && !this.E0) {
            ((qy6) rqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            lz6 lz6Var = new lz6(n());
            this.F0 = lz6Var;
            lz6Var.i(this.G0);
        } else {
            this.F0 = new qy6(n());
        }
        return this.F0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar != null) {
            if (this.E0) {
                ((lz6) rqVar).j();
            } else {
                ((qy6) rqVar).s();
            }
        }
    }
}
