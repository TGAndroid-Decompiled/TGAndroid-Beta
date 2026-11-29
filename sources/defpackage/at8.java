package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class at8 extends ProfileStoriesView {
    public final Context u0;
    public final ProfileActivity v0;

    public at8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, a46 a46Var, xs8 xs8Var, wqb wqbVar, Context context2) {
        super(context, i, j, z, a46Var, xs8Var, wqbVar);
        this.v0 = profileActivity;
        this.u0 = context2;
    }

    @Override
    public final void e(dr8 dr8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.v0;
        long a = profileActivity.a();
        z8b P1 = profileActivity.getMessagesController().P1();
        boolean J = P1.J(a);
        Context context = this.u0;
        if (!J && !P1.L(a) && !P1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.e1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.w2.stories, dr8Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.v2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.v2.stories, dr8Var);
                return;
            } else {
                profileActivity.U1();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, dr8Var);
    }
}
