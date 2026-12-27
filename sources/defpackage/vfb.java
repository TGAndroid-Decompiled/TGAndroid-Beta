package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class vfb implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public vfb(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                a79 a79Var = profileActivity.R;
                if (a79Var != null) {
                    a79Var.l1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new uh1(null));
                return;
        }
    }
}
