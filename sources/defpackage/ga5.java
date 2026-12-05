package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ga5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nd5 b;

    public ga5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (nd5Var.n2 && (S instanceof bw1)) {
                    ((bw1) S).ia(true, true);
                    return;
                }
                return;
            case 1:
                nd5Var.dismiss();
                return;
            case 2:
                nd5Var.g2 = null;
                return;
            default:
                nd5Var.u3 = null;
                return;
        }
    }
}
