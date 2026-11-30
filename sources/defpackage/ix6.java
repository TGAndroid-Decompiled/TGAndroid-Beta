package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class ix6 extends fg3 {
    public boolean B0 = false;
    public dp C0;
    public iy6 D0;

    public ix6() {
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
            ((hx6) dpVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            cy6 cy6Var = new cy6(n());
            this.C0 = cy6Var;
            cy6Var.i(this.D0);
        } else {
            this.C0 = new hx6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar != null) {
            if (this.B0) {
                ((cy6) dpVar).j();
            } else {
                ((hx6) dpVar).s();
            }
        }
    }
}
