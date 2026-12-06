package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ma5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final td5 b;

    public ma5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (td5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                td5Var.dismiss();
                return;
            case 2:
                td5Var.g2 = null;
                return;
            default:
                td5Var.u3 = null;
                return;
        }
    }
}
