package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class t69 extends z2b {
    public final ProfileActivity T0;

    public t69(ProfileActivity profileActivity, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.T0 = profileActivity;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        super.L(i, f, f2, ef4Var);
        RectF rectF = ProfileActivity.v7;
        this.T0.k4();
    }
}
