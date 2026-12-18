package defpackage;

import org.telegram.ui.ProfileActivity;
public final class o69 extends zha {
    public final ProfileActivity e;

    public o69(ProfileActivity profileActivity, n69 n69Var) {
        super(n69Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.n6 = null;
    }
}
