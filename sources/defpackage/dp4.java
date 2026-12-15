package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class dp4 implements Runnable {
    public final byte a;
    public final ip4 b;

    public dp4(ip4 ip4Var, byte b) {
        this.a = b;
        this.b = ip4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ip4 ip4Var = this.b;
        switch (b) {
            case 0:
                goa.J();
                Context context = ip4Var.getContext();
                if (goa.F0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(context, hi6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.x3((Activity) ip4Var.getContext(), false);
                return;
            default:
                ip4Var.n = true;
                try {
                    ip4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
