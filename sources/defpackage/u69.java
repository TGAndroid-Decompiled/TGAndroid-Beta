package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class u69 extends q99 {
    public final ProfileActivity w1;

    public u69(ProfileActivity profileActivity, Context context, long j, a aVar, i69 i69Var, t69 t69Var, m99 m99Var, i99 i99Var) {
        super(context, j, aVar, i69Var, t69Var, m99Var, i99Var);
        this.w1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
