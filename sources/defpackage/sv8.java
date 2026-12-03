package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class sv8 extends py8 {
    public final ProfileActivity t1;

    public sv8(ProfileActivity profileActivity, Context context, long j, a aVar, iv8 iv8Var, rv8 rv8Var, ly8 ly8Var, hy8 hy8Var) {
        super(context, j, aVar, iv8Var, rv8Var, ly8Var, hy8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
