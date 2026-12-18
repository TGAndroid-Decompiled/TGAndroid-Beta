package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class b77 extends dl3 {
    public boolean E0 = false;
    public eq F0;
    public b87 G0;

    public b77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        eq eqVar = this.F0;
        if (eqVar != null && !this.E0) {
            ((a77) eqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            v77 v77Var = new v77(n());
            this.F0 = v77Var;
            v77Var.i(this.G0);
        } else {
            this.F0 = new a77(n());
        }
        return this.F0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        eq eqVar = this.F0;
        if (eqVar != null) {
            if (this.E0) {
                ((v77) eqVar).j();
            } else {
                ((a77) eqVar).s();
            }
        }
    }
}
