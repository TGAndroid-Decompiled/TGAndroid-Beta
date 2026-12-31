package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class nza implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public nza(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                dv8 dv8Var = profileActivity.R;
                if (dv8Var != null) {
                    dv8Var.m1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new yf1(null));
                return;
        }
    }
}
