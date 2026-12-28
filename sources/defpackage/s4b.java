package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class s4b implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public s4b(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                my8 my8Var = profileActivity.R;
                if (my8Var != null) {
                    my8Var.m1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new mg1(null));
                return;
        }
    }
}
