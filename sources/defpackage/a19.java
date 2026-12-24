package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class a19 extends y39 {
    public final ProfileActivity t1;

    public a19(ProfileActivity profileActivity, Context context, long j, a aVar, q09 q09Var, z09 z09Var, u39 u39Var, p39 p39Var) {
        super(context, j, aVar, q09Var, z09Var, u39Var, p39Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.u5 = f;
        profileActivity.N1();
    }
}
