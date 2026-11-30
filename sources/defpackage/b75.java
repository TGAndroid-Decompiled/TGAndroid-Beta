package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b75 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ha5 b;

    public b75(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (ha5Var.r2 && (S instanceof cv1)) {
                    ((cv1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                ha5Var.dismiss();
                return;
            case 2:
                ha5Var.k2 = null;
                return;
            default:
                ha5Var.y3 = null;
                return;
        }
    }
}
