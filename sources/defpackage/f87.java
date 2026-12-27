package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class f87 extends am3 {
    public boolean E0 = false;
    public cr F0;
    public f97 G0;

    public f87() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        cr crVar = this.F0;
        if (crVar != null && !this.E0) {
            ((e87) crVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            z87 z87Var = new z87(n());
            this.F0 = z87Var;
            z87Var.i(this.G0);
        } else {
            this.F0 = new e87(n());
        }
        return this.F0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        cr crVar = this.F0;
        if (crVar != null) {
            if (this.E0) {
                ((z87) crVar).j();
            } else {
                ((e87) crVar).s();
            }
        }
    }
}
