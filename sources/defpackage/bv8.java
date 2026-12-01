package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class bv8 extends wx8 {
    public final ProfileActivity t1;

    public bv8(ProfileActivity profileActivity, Context context, long j, a aVar, ru8 ru8Var, av8 av8Var, sx8 sx8Var, ox8 ox8Var) {
        super(context, j, aVar, ru8Var, av8Var, sx8Var, ox8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
