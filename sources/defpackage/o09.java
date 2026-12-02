package defpackage;

import org.telegram.ui.ProfileActivity;
public final class o09 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public o09(ProfileActivity profileActivity, byte b) {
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
                qw8 qw8Var = profileActivity.O;
                if (qw8Var != null) {
                    qw8Var.f1(14);
                    profileActivity.k3(false);
                    return;
                }
                return;
        }
    }
}
