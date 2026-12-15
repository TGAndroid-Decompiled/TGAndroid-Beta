package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class ez8 extends h29 {
    public final ProfileActivity t1;

    public ez8(ProfileActivity profileActivity, Context context, long j, a aVar, uy8 uy8Var, dz8 dz8Var, d29 d29Var, y19 y19Var) {
        super(context, j, aVar, uy8Var, dz8Var, d29Var, y19Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
