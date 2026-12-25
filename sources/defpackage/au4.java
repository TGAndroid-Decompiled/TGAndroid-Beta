package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;
public final class au4 implements Runnable {
    public final byte a;
    public final fu4 b;

    public au4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                xwa.L();
                Context context = fu4Var.getContext();
                if (xwa.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(context, uo6.M0(i, null), 0).show();
                return;
            case 1:
                ProfileActivity.J3((Activity) fu4Var.getContext(), false);
                return;
            default:
                fu4Var.n = true;
                try {
                    fu4Var.performHapticFeedback(0);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
