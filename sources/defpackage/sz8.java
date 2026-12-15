package defpackage;

import org.telegram.ui.ProfileActivity;
public final class sz8 extends baa {
    public final ProfileActivity e;

    public sz8(ProfileActivity profileActivity, rz8 rz8Var) {
        super(rz8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
