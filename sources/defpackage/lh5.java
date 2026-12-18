package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lh5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rk5 b;

    public lh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (rk5Var.q2 && (S instanceof zw1)) {
                    ((zw1) S).ma(true, true);
                    return;
                }
                return;
            case 1:
                rk5Var.dismiss();
                return;
            case 2:
                rk5Var.j2 = null;
                return;
            default:
                rk5Var.x3 = null;
                return;
        }
    }
}
