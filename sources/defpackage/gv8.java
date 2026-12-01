package defpackage;

import org.telegram.ui.ProfileActivity;
public final class gv8 extends u5a {
    public final ProfileActivity e;

    public gv8(ProfileActivity profileActivity, fv8 fv8Var) {
        super(fv8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
