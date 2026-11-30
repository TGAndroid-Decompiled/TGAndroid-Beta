package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class lu8 extends cpa {
    public final ProfileActivity E0;

    public lu8(ProfileActivity profileActivity, Context context, trb trbVar) {
        super(context, trbVar);
        this.E0 = profileActivity;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        super.B(i, f, f2, e94Var);
        RectF rectF = ProfileActivity.Z6;
        this.E0.R3();
    }
}
