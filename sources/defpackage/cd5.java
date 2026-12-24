package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cd5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jg5 b;

    public cd5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (jg5Var.n2 && (T instanceof zv1)) {
                    ((zv1) T).ha(true, true);
                    return;
                }
                return;
            case 1:
                jg5Var.dismiss();
                return;
            case 2:
                jg5Var.g2 = null;
                return;
            default:
                jg5Var.u3 = null;
                return;
        }
    }
}
