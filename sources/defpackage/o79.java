package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class o79 extends la9 {
    public final ProfileActivity w1;

    public o79(ProfileActivity profileActivity, Context context, long j, a aVar, c79 c79Var, n79 n79Var, ha9 ha9Var, da9 da9Var) {
        super(context, j, aVar, c79Var, n79Var, ha9Var, da9Var);
        this.w1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
