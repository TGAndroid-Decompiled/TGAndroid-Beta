package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ew8 extends ara {
    public final ProfileActivity Q0;

    public ew8(ProfileActivity profileActivity, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.Q0 = profileActivity;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        super.D(i, f, f2, ta4Var);
        RectF rectF = ProfileActivity.Z6;
        this.Q0.S3();
    }
}
