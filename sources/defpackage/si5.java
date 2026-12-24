package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class si5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yl5 b;

    public si5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (yl5Var.q2 && (T instanceof yx1)) {
                    ((yx1) T).pa(true, true);
                    return;
                }
                return;
            case 1:
                yl5Var.dismiss();
                return;
            case 2:
                yl5Var.j2 = null;
                return;
            default:
                yl5Var.x3 = null;
                return;
        }
    }
}
