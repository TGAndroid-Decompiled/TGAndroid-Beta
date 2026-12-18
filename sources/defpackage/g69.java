package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class g69 extends ProfileStoriesView {
    public final Context x0;
    public final ProfileActivity y0;

    public g69(ProfileActivity profileActivity, Context context, int i, long j, boolean z, la6 la6Var, d69 d69Var, f6c f6cVar, Context context2) {
        super(context, i, j, z, la6Var, d69Var, f6cVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override
    public final void e(it8 it8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        vnb O1 = profileActivity.getMessagesController().O1();
        boolean J = O1.J(a);
        Context context = this.x0;
        if (!J && !O1.L(a) && !O1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.z2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, it8Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.y2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, it8Var);
                return;
            } else {
                profileActivity.h2();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, it8Var);
    }
}
