package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class ep4 implements Runnable {
    public final byte a;
    public final jp4 b;

    public ep4(jp4 jp4Var, byte b) {
        this.a = b;
        this.b = jp4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        jp4 jp4Var = this.b;
        switch (b) {
            case 0:
                hoa.J();
                Context context = jp4Var.getContext();
                if (hoa.F0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(context, ii6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.x3((Activity) jp4Var.getContext(), false);
                return;
            default:
                jp4Var.n = true;
                try {
                    jp4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
