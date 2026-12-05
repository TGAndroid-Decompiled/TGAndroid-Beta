package defpackage;

import org.telegram.ui.ProfileActivity;
public final class hx8 extends w7a {
    public final ProfileActivity e;

    public hx8(ProfileActivity profileActivity, gx8 gx8Var) {
        super(gx8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
