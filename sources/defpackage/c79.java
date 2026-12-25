package defpackage;

import org.telegram.ui.ProfileActivity;
public final class c79 extends oia {
    public final ProfileActivity e;

    public c79(ProfileActivity profileActivity, b79 b79Var) {
        super(b79Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
