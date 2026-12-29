package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class l6b implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public l6b(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                e09 e09Var = profileActivity.R;
                if (e09Var != null) {
                    e09Var.m1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new ng1(null));
                return;
        }
    }
}
