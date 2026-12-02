package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class sv8 extends oy8 {
    public final ProfileActivity t1;

    public sv8(ProfileActivity profileActivity, Context context, long j, a aVar, iv8 iv8Var, rv8 rv8Var, ky8 ky8Var, gy8 gy8Var) {
        super(context, j, aVar, iv8Var, rv8Var, ky8Var, gy8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
