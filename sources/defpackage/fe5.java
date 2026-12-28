package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fe5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final mg5 b;

    public fe5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (mg5Var.q2 && (T instanceof yv1)) {
                    ((yv1) T).ta(true, true);
                    return;
                }
                return;
            case 1:
                mg5Var.dismiss();
                return;
            case 2:
                mg5Var.j2 = null;
                return;
            default:
                mg5Var.x3 = null;
                return;
        }
    }
}
