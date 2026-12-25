package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class cfb implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public cfb(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                g69 g69Var = profileActivity.R;
                if (g69Var != null) {
                    g69Var.l1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new yh1(null));
                return;
        }
    }
}
