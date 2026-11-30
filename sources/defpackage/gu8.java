package defpackage;

import org.telegram.ui.ProfileActivity;
public final class gu8 extends v4a {
    public final ProfileActivity e;

    public gu8(ProfileActivity profileActivity, fu8 fu8Var) {
        super(fu8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
