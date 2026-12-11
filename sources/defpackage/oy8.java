package defpackage;

import org.telegram.ui.ProfileActivity;
public final class oy8 extends u8a {
    public final ProfileActivity e;

    public oy8(ProfileActivity profileActivity, ny8 ny8Var) {
        super(ny8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
