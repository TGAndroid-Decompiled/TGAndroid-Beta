package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class e69 extends f99 {
    public final ProfileActivity w1;

    public e69(ProfileActivity profileActivity, Context context, long j, a aVar, u59 u59Var, d69 d69Var, a99 a99Var, w89 w89Var) {
        super(context, j, aVar, u59Var, d69Var, a99Var, w89Var);
        this.w1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.w5 = f;
        profileActivity.V1();
    }
}
