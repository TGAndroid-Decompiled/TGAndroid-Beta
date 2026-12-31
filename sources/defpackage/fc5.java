package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class fc5 extends ey8 {
    public final byte w1 = 1;
    public final ss7 x1;

    public fc5(ProfileActivity profileActivity, Context context, long j, a aVar, fv8 fv8Var, ov8 ov8Var, ay8 ay8Var, wx8 wx8Var) {
        super(context, j, aVar, fv8Var, ov8Var, ay8Var, wx8Var);
        this.x1 = profileActivity;
    }

    @Override
    public final void invalidate() {
        switch (this.w1) {
            case 0:
                super.invalidate();
                ((rd5) this.x1).b.invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        switch (this.w1) {
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.x1;
                profileActivity.C5 = f;
                profileActivity.V1();
                return;
            default:
                super.setCustomAvatarProgress(f);
                return;
        }
    }

    public fc5(rd5 rd5Var, LaunchActivity launchActivity, pz0 pz0Var, mx mxVar, ec5 ec5Var) {
        super(launchActivity, pz0Var, mxVar, ec5Var);
        this.x1 = rd5Var;
    }
}
