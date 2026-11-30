package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class os8 extends kv8 {
    public final ProfileActivity t1;

    public os8(ProfileActivity profileActivity, Context context, long j, a aVar, es8 es8Var, ns8 ns8Var, gv8 gv8Var, cv8 cv8Var) {
        super(context, j, aVar, es8Var, ns8Var, gv8Var, cv8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
