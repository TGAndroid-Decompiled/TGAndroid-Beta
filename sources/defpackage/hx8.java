package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class hx8 extends g09 {
    public final ProfileActivity t1;

    public hx8(ProfileActivity profileActivity, Context context, long j, a aVar, xw8 xw8Var, gx8 gx8Var, c09 c09Var, yz8 yz8Var) {
        super(context, j, aVar, xw8Var, gx8Var, c09Var, yz8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.N1();
    }
}
