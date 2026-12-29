package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class b19 extends gva {
    public final ProfileActivity T0;

    public b19(ProfileActivity profileActivity, Context context, ule uleVar) {
        super(context, uleVar);
        this.T0 = profileActivity;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        super.G(i, f, f2, mc4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
