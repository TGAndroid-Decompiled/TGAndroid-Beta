package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class cu4 implements Runnable {
    public final byte a;
    public final hu4 b;

    public cu4(hu4 hu4Var, byte b) {
        this.a = b;
        this.b = hu4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hu4 hu4Var = this.b;
        switch (b) {
            case 0:
                yxa.L();
                Context context = hu4Var.getContext();
                if (yxa.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, xo6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) hu4Var.getContext(), false);
                return;
            default:
                hu4Var.n = true;
                try {
                    hu4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
