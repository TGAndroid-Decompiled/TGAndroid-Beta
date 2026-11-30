package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f85 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final lb5 b;

    public f85(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (lb5Var.r2 && (S instanceof cv1)) {
                    ((cv1) S).ha(true, true);
                    return;
                }
                return;
            case 1:
                lb5Var.dismiss();
                return;
            case 2:
                lb5Var.k2 = null;
                return;
            default:
                lb5Var.y3 = null;
                return;
        }
    }
}
