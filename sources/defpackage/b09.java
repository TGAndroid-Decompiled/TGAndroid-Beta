package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class b09 extends eva {
    public final ProfileActivity Q0;

    public b09(ProfileActivity profileActivity, Context context, cyb cybVar) {
        super(context, cybVar);
        this.Q0 = profileActivity;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        super.u(i, f, f2, rb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
