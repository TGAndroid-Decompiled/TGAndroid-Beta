package defpackage;

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class qv8 extends ProfileStoriesView {
    public final Context x0;
    public final ProfileActivity y0;

    public qv8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, ju5 ju5Var, ov8 ov8Var, wue wueVar, Context context2) {
        super(context, i, j, z, ju5Var, ov8Var, wueVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override
    public final void e(g88 g88Var) {
        qnc qncVar;
        qnc qncVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        t8b S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (!J && !S1.L(a) && !S1.P(a)) {
            t8d t8dVar = profileActivity.z2;
            if (t8dVar != null && (qncVar2 = t8dVar.stories) != null && !qncVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, g88Var);
                return;
            }
            lqb lqbVar = profileActivity.y2;
            if (lqbVar != null && (qncVar = lqbVar.stories) != null && !qncVar.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, g88Var);
                return;
            } else {
                profileActivity.g2();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, g88Var);
    }
}
