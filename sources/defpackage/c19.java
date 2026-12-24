package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class c19 extends ProfileStoriesView {
    public final Context u0;
    public final ProfileActivity v0;

    public c19(ProfileActivity profileActivity, Context context, int i, long j, boolean z, bm6 bm6Var, z09 z09Var, k0c k0cVar, Context context2) {
        super(context, i, j, z, bm6Var, z09Var, k0cVar);
        this.v0 = profileActivity;
        this.u0 = context2;
    }

    @Override
    public final void e(hm8 hm8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.v0;
        long a = profileActivity.a();
        yhb Q1 = profileActivity.getMessagesController().Q1();
        boolean J = Q1.J(a);
        Context context = this.u0;
        if (!J && !Q1.L(a) && !Q1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.e1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.w2.stories, hm8Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.v2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.v2.stories, hm8Var);
                return;
            } else {
                profileActivity.Y1();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, hm8Var);
    }
}
