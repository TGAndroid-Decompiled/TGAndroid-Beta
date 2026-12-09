package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class ny8 extends p19 {
    public final ProfileActivity t1;

    public ny8(ProfileActivity profileActivity, Context context, long j, a aVar, dy8 dy8Var, my8 my8Var, k19 k19Var, g19 g19Var) {
        super(context, j, aVar, dy8Var, my8Var, k19Var, g19Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.N1();
    }
}
