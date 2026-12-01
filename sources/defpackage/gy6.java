package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class gy6 extends yg3 {
    public boolean B0 = false;
    public cp C0;
    public hz6 D0;

    public gy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        cp cpVar = this.C0;
        if (cpVar != null && !this.B0) {
            ((fy6) cpVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            az6 az6Var = new az6(n());
            this.C0 = az6Var;
            az6Var.i(this.D0);
        } else {
            this.C0 = new fy6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cp cpVar = this.C0;
        if (cpVar != null) {
            if (this.B0) {
                ((az6) cpVar).j();
            } else {
                ((fy6) cpVar).s();
            }
        }
    }
}
