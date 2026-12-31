package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class mn4 implements Runnable {
    public final byte a;
    public final rn4 b;

    public mn4(rn4 rn4Var, byte b) {
        this.a = b;
        this.b = rn4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        rn4 rn4Var = this.b;
        switch (b) {
            case 0:
                oia.L();
                Context context = rn4Var.getContext();
                if (oia.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, rf6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) rn4Var.getContext(), false);
                return;
            default:
                rn4Var.n = true;
                try {
                    rn4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
