package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oi5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ul5 b;

    public oi5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (ul5Var.q2 && (T instanceof wx1)) {
                    ((wx1) T).qa(true, true);
                    return;
                }
                return;
            case 1:
                ul5Var.dismiss();
                return;
            case 2:
                ul5Var.j2 = null;
                return;
            default:
                ul5Var.x3 = null;
                return;
        }
    }
}
