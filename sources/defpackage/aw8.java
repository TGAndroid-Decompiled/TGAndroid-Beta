package defpackage;

import org.telegram.ui.ProfileActivity;
public final class aw8 extends o6a {
    public final ProfileActivity e;

    public aw8(ProfileActivity profileActivity, zv8 zv8Var) {
        super(zv8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
