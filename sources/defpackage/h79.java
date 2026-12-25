package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class h79 extends v3b {
    public final ProfileActivity T0;

    public h79(ProfileActivity profileActivity, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.T0 = profileActivity;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        super.w(i, f, f2, gg4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
