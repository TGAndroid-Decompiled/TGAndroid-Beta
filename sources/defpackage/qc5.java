package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qc5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vf5 b;

    public qc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (vf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    return;
                }
                return;
            case 1:
                vf5Var.dismiss();
                return;
            case 2:
                vf5Var.g2 = null;
                return;
            default:
                vf5Var.u3 = null;
                return;
        }
    }
}
