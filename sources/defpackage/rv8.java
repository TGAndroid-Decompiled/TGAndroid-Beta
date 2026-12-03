package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class rv8 extends ny8 {
    public final ProfileActivity t1;

    public rv8(ProfileActivity profileActivity, Context context, long j, a aVar, hv8 hv8Var, qv8 qv8Var, jy8 jy8Var, fy8 fy8Var) {
        super(context, j, aVar, hv8Var, qv8Var, jy8Var, fy8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
