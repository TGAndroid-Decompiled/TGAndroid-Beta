package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class cp4 implements Runnable {
    public final byte a;
    public final hp4 b;

    public cp4(hp4 hp4Var, byte b) {
        this.a = b;
        this.b = hp4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hp4 hp4Var = this.b;
        switch (b) {
            case 0:
                hqa.L();
                Context context = hp4Var.getContext();
                if (hqa.G0) {
                    i = 2131751574;
                } else {
                    i = 2131751575;
                }
                Toast.makeText(context, wi6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.z3((Activity) hp4Var.getContext(), false);
                return;
            default:
                hp4Var.n = true;
                try {
                    hp4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
