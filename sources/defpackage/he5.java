package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class he5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final og5 b;

    public he5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (og5Var.q2 && (T instanceof yv1)) {
                    ((yv1) T).ta(true, true);
                    return;
                }
                return;
            case 1:
                og5Var.dismiss();
                return;
            case 2:
                og5Var.j2 = null;
                return;
            default:
                og5Var.x3 = null;
                return;
        }
    }
}
