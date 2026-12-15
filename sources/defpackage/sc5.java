package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sc5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xf5 b;

    public sc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (xf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    return;
                }
                return;
            case 1:
                xf5Var.dismiss();
                return;
            case 2:
                xf5Var.g2 = null;
                return;
            default:
                xf5Var.u3 = null;
                return;
        }
    }
}
