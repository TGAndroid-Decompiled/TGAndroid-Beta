package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class vt4 implements Runnable {
    public final byte a;
    public final au4 b;

    public vt4(au4 au4Var, byte b) {
        this.a = b;
        this.b = au4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        au4 au4Var = this.b;
        switch (b) {
            case 0:
                pxa.L();
                Context context = au4Var.getContext();
                if (pxa.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, qo6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) au4Var.getContext(), false);
                return;
            default:
                au4Var.n = true;
                try {
                    au4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
