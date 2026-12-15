package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class iz8 extends k29 {
    public final ProfileActivity t1;

    public iz8(ProfileActivity profileActivity, Context context, long j, a aVar, yy8 yy8Var, hz8 hz8Var, g29 g29Var, b29 b29Var) {
        super(context, j, aVar, yy8Var, hz8Var, g29Var, b29Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
