package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nc5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final sf5 b;

    public nc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (sf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    return;
                }
                return;
            case 1:
                sf5Var.dismiss();
                return;
            case 2:
                sf5Var.g2 = null;
                return;
            default:
                sf5Var.u3 = null;
                return;
        }
    }
}
