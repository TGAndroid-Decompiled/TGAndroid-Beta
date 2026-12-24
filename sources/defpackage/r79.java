package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class r79 extends pa9 {
    public final ProfileActivity w1;

    public r79(ProfileActivity profileActivity, Context context, long j, a aVar, h79 h79Var, q79 q79Var, la9 la9Var, ha9 ha9Var) {
        super(context, j, aVar, h79Var, q79Var, la9Var, ha9Var);
        this.w1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
