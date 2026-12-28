package defpackage;

import org.telegram.ui.ProfileActivity;
public final class fz8 extends m9a {
    public final ProfileActivity e;

    public fz8(ProfileActivity profileActivity, ez8 ez8Var) {
        super(ez8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
