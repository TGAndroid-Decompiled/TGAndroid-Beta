package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c95 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jc5 b;

    public c95(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (jc5Var.n2 && (S instanceof ov1)) {
                    ((ov1) S).ha(true, true);
                    return;
                }
                return;
            case 1:
                jc5Var.dismiss();
                return;
            case 2:
                jc5Var.g2 = null;
                return;
            default:
                jc5Var.u3 = null;
                return;
        }
    }
}
