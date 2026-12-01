package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class cv8 extends xx8 {
    public final ProfileActivity t1;

    public cv8(ProfileActivity profileActivity, Context context, long j, a aVar, su8 su8Var, bv8 bv8Var, tx8 tx8Var, px8 px8Var) {
        super(context, j, aVar, su8Var, bv8Var, tx8Var, px8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
