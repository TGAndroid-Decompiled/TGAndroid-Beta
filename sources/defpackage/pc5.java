package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pc5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final uf5 b;

    public pc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (uf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    return;
                }
                return;
            case 1:
                uf5Var.dismiss();
                return;
            case 2:
                uf5Var.g2 = null;
                return;
            default:
                uf5Var.u3 = null;
                return;
        }
    }
}
