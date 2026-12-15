package defpackage;

import org.telegram.ui.ProfileActivity;
public final class oz8 extends y9a {
    public final ProfileActivity e;

    public oz8(ProfileActivity profileActivity, nz8 nz8Var) {
        super(nz8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
