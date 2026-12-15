package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class cu7 implements Runnable {
    public final byte a;
    public final eu7 b;
    public final long c;

    public cu7(eu7 eu7Var, long j, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                eu7Var.a.presentFragment(gw1.da(j));
                return;
            case 1:
                eu7Var.a.presentFragment(ProfileActivity.b3(j));
                return;
            default:
                pt7 pt7Var = eu7Var.a;
                Activity parentActivity = pt7Var.getParentActivity();
                int i = gyb.oj;
                cyb cybVar = eu7Var.b;
                e41 v = m41.v(parentActivity, pt7Var, null, 1, this.c, 1, gyb.u0(i, cybVar), gyb.u0(gyb.qj, cybVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
