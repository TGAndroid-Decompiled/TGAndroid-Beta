package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nb5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rd5 b;

    public nb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (rd5Var.q2 && (T instanceof wu1)) {
                    ((wu1) T).ta(true, true);
                    return;
                }
                return;
            case 1:
                rd5Var.dismiss();
                return;
            case 2:
                rd5Var.j2 = null;
                return;
            default:
                rd5Var.x3 = null;
                return;
        }
    }
}
