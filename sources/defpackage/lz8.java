package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class lz8 extends n29 {
    public final ProfileActivity t1;

    public lz8(ProfileActivity profileActivity, Context context, long j, a aVar, bz8 bz8Var, kz8 kz8Var, j29 j29Var, e29 e29Var) {
        super(context, j, aVar, bz8Var, kz8Var, j29Var, e29Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
