package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class ev8 extends ProfileStoriesView {
    public final Context u0;
    public final ProfileActivity v0;

    public ev8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, f56 f56Var, bv8 bv8Var, atb atbVar, Context context2) {
        super(context, i, j, z, f56Var, bv8Var, atbVar);
        this.v0 = profileActivity;
        this.u0 = context2;
    }

    @Override
    public final void e(li4 li4Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.v0;
        long a = profileActivity.a();
        ebb O1 = profileActivity.getMessagesController().O1();
        boolean J = O1.J(a);
        Context context = this.u0;
        if (!J && !O1.L(a) && !O1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.e1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.w2.stories, li4Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.v2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.v2.stories, li4Var);
                return;
            } else {
                profileActivity.T1();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, li4Var);
    }
}
