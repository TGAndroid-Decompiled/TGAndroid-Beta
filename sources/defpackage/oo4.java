package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class oo4 implements Runnable {
    public final byte a;
    public final uo4 b;

    public oo4(uo4 uo4Var, byte b) {
        this.a = b;
        this.b = uo4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        uo4 uo4Var = this.b;
        switch (b) {
            case 0:
                bna.J();
                Context context = uo4Var.getContext();
                if (bna.E0) {
                    i = 2131751576;
                } else {
                    i = 2131751577;
                }
                Toast.makeText(context, kh6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.w3((Activity) uo4Var.getContext(), false);
                return;
            default:
                uo4Var.n = true;
                try {
                    uo4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
