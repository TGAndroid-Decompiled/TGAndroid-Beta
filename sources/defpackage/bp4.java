package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class bp4 implements Runnable {
    public final byte a;
    public final gp4 b;

    public bp4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                doa.J();
                Context context = gp4Var.getContext();
                if (doa.F0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(context, fi6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.x3((Activity) gp4Var.getContext(), false);
                return;
            default:
                gp4Var.n = true;
                try {
                    gp4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
