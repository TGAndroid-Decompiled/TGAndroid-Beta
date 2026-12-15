package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class jz8 extends l29 {
    public final ProfileActivity t1;

    public jz8(ProfileActivity profileActivity, Context context, long j, a aVar, zy8 zy8Var, iz8 iz8Var, h29 h29Var, c29 c29Var) {
        super(context, j, aVar, zy8Var, iz8Var, h29Var, c29Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
