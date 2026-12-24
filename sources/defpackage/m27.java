package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class m27 extends ni3 {
    public boolean B0 = false;
    public dq C0;
    public m37 D0;

    public m27() {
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
            ((l27) dqVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            g37 g37Var = new g37(n());
            this.C0 = g37Var;
            g37Var.i(this.D0);
        } else {
            this.C0 = new l27(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((g37) dqVar).j();
            } else {
                ((l27) dqVar).s();
            }
        }
    }
}
