package defpackage;

import org.telegram.ui.ProfileActivity;
public final class rx8 extends h8a {
    public final ProfileActivity e;

    public rx8(ProfileActivity profileActivity, qx8 qx8Var) {
        super(qx8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
