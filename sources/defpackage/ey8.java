package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class ey8 extends e19 {
    public final ProfileActivity t1;

    public ey8(ProfileActivity profileActivity, Context context, long j, a aVar, ux8 ux8Var, dy8 dy8Var, a19 a19Var, w09 w09Var) {
        super(context, j, aVar, ux8Var, dy8Var, a19Var, w09Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
