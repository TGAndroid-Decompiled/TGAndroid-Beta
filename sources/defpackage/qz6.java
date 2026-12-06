package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class qz6 extends xh3 {
    public boolean B0 = false;
    public vp C0;
    public r07 D0;

    public qz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        vp vpVar = this.C0;
        if (vpVar != null && !this.B0) {
            ((pz6) vpVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            k07 k07Var = new k07(n());
            this.C0 = k07Var;
            k07Var.i(this.D0);
        } else {
            this.C0 = new pz6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        vp vpVar = this.C0;
        if (vpVar != null) {
            if (this.B0) {
                ((k07) vpVar).j();
            } else {
                ((pz6) vpVar).s();
            }
        }
    }
}
