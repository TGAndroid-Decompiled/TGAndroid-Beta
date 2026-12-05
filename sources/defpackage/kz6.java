package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class kz6 extends rh3 {
    public boolean B0 = false;
    public qp C0;
    public l07 D0;

    public kz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        qp qpVar = this.C0;
        if (qpVar != null && !this.B0) {
            ((jz6) qpVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            e07 e07Var = new e07(n());
            this.C0 = e07Var;
            e07Var.i(this.D0);
        } else {
            this.C0 = new jz6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar != null) {
            if (this.B0) {
                ((e07) qpVar).j();
            } else {
                ((jz6) qpVar).s();
            }
        }
    }
}
