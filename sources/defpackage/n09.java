package defpackage;

import org.telegram.ui.ProfileActivity;
public final class n09 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public n09(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                profileActivity.k3(true);
                return;
            default:
                pw8 pw8Var = profileActivity.O;
                if (pw8Var != null) {
                    pw8Var.f1(14);
                    profileActivity.k3(false);
                    return;
                }
                return;
        }
    }
}
