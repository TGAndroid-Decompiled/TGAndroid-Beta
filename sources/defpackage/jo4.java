package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class jo4 implements Runnable {
    public final byte a;
    public final oo4 b;

    public jo4(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                fma.J();
                Context context = oo4Var.getContext();
                if (fma.E0) {
                    i = 2131751576;
                } else {
                    i = 2131751577;
                }
                Toast.makeText(context, fg6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.w3((Activity) oo4Var.getContext(), false);
                return;
            default:
                oo4Var.n = true;
                try {
                    oo4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
