package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class no4 implements Runnable {
    public final byte a;
    public final so4 b;

    public no4(so4 so4Var, byte b) {
        this.a = b;
        this.b = so4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        so4 so4Var = this.b;
        switch (b) {
            case 0:
                uma.J();
                Context context = so4Var.getContext();
                if (uma.E0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(context, jh6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.x3((Activity) so4Var.getContext(), false);
                return;
            default:
                so4Var.n = true;
                try {
                    so4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
