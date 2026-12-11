package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rb5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xe5 b;

    public rb5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (xe5Var.n2 && (S instanceof hw1)) {
                    ((hw1) S).ja(true, true);
                    return;
                }
                return;
            case 1:
                xe5Var.dismiss();
                return;
            case 2:
                xe5Var.g2 = null;
                return;
            default:
                xe5Var.u3 = null;
                return;
        }
    }
}
