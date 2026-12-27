package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class b89 extends n4b {
    public final ProfileActivity T0;

    public b89(ProfileActivity profileActivity, Context context, krd krdVar) {
        super(context, krdVar);
        this.T0 = profileActivity;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        super.P(i, f, f2, bg4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
