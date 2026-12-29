package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class o27 extends dj3 {
    public boolean E0 = false;
    public pq F0;
    public p37 G0;

    public o27() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        pq pqVar = this.F0;
        if (pqVar != null && !this.E0) {
            ((n27) pqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            i37 i37Var = new i37(n());
            this.F0 = i37Var;
            i37Var.i(this.G0);
        } else {
            this.F0 = new n27(n());
        }
        return this.F0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        pq pqVar = this.F0;
        if (pqVar != null) {
            if (this.E0) {
                ((i37) pqVar).j();
            } else {
                ((n27) pqVar).s();
            }
        }
    }
}
