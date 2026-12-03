package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class tv8 extends ProfileStoriesView {
    public final Context u0;
    public final ProfileActivity v0;

    public tv8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, z56 z56Var, qv8 qv8Var, rtb rtbVar, Context context2) {
        super(context, i, j, z, z56Var, qv8Var, rtbVar);
        this.v0 = profileActivity;
        this.u0 = context2;
    }

    @Override
    public final void e(xt8 xt8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.v0;
        long a = profileActivity.a();
        wbb O1 = profileActivity.getMessagesController().O1();
        boolean J = O1.J(a);
        Context context = this.u0;
        if (!J && !O1.L(a) && !O1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.e1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.w2.stories, xt8Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.v2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.v2.stories, xt8Var);
                return;
            } else {
                profileActivity.T1();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, xt8Var);
    }
}
