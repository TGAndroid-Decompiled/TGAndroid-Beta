package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ji5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final pl5 b;

    public ji5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (pl5Var.q2 && (T instanceof rx1)) {
                    ((rx1) T).ta(true, true);
                    return;
                }
                return;
            case 1:
                pl5Var.dismiss();
                return;
            case 2:
                pl5Var.j2 = null;
                return;
            default:
                pl5Var.x3 = null;
                return;
        }
    }
}
