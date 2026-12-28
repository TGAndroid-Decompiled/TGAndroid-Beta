package defpackage;

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class az8 extends ProfileStoriesView {
    public final Context x0;
    public final ProfileActivity y0;

    public az8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, sx5 sx5Var, yy8 yy8Var, wie wieVar, Context context2) {
        super(context, i, j, z, sx5Var, yy8Var, wieVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override
    public final void e(p77 p77Var) {
        nic nicVar;
        nic nicVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        deb S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (!J && !S1.L(a) && !S1.P(a)) {
            rzc rzcVar = profileActivity.z2;
            if (rzcVar != null && (nicVar2 = rzcVar.stories) != null && !nicVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, p77Var);
                return;
            }
            vub vubVar = profileActivity.y2;
            if (vubVar != null && (nicVar = vubVar.stories) != null && !nicVar.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, p77Var);
                return;
            } else {
                profileActivity.g2();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, p77Var);
    }
}
