package defpackage;

import org.telegram.ui.ProfileActivity;
public final class kv8 extends y5a {
    public final ProfileActivity e;

    public kv8(ProfileActivity profileActivity, jv8 jv8Var) {
        super(jv8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
