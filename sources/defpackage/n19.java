package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class n19 extends dxa {
    public final ProfileActivity Q0;

    public n19(ProfileActivity profileActivity, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.Q0 = profileActivity;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        super.y(i, f, f2, ob4Var);
        RectF rectF = ProfileActivity.g7;
        this.Q0.f4();
    }
}
