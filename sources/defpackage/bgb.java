package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class bgb implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public bgb(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                f79 f79Var = profileActivity.R;
                if (f79Var != null) {
                    f79Var.l1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new ai1(null));
                return;
        }
    }
}
